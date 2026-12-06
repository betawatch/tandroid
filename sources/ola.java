// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ola extends be9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ qla h;

    public ola(qla qlaVar, Context context) {
        this.h = qlaVar;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f != 1;
    }

    public final TLRPC.TL_forumTopic E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_forumTopic) this.f.get(i2);
    }

    @Override // ie9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // ie9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        long j;
        if (ef9Var.f == 0) {
            ama amaVar = (ama) ef9Var.a;
            if (i == 1 && this.d) {
                amaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                qla qlaVar = this.h;
                TLRPC.Dialog dialog = qlaVar.t2;
                boolean z = E != null && qlaVar.L1.h((long) E.id) >= 0;
                rla rlaVar = amaVar.b;
                int i2 = amaVar.f;
                gf0 gf0Var = amaVar.a;
                TextView textView = amaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(qh7.s1(i2).A1(ai3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (se2.p0(M0)) {
                        gf0Var.setAnimatedEmojiDrawable(null);
                        gf0Var.setImageDrawable(null);
                        long n = ai3.n(E.from_id);
                        if (ai3.D(n)) {
                            TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(n));
                            qwb.X(textView, svb.j5, amaVar.h);
                            rlaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(nx2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            gf0Var.g(X1, rlaVar);
                            gf0Var.setRoundRadius(ul.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = qh7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            rlaVar.p(M02);
                            gf0Var.g(M0, rlaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        gf0Var.setImageDrawable(null);
                        gf0Var.setAnimatedEmojiDrawable(new jm(13, uic.t0, E.icon_emoji_id));
                    } else {
                        gf0Var.setAnimatedEmojiDrawable(null);
                        sr4 sr4Var = new sr4(E.icon_color);
                        e76 e76Var = new e76(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        e76Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        e76Var.i = 1.8f;
                        uo2 uo2Var = new uo2(sr4Var, e76Var, 0, 0);
                        uo2Var.x = true;
                        gf0Var.setImageDrawable(uo2Var);
                    }
                    gf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? ul.M(28.0f) : ul.M(16.0f));
                    amaVar.d = dialog.id;
                    amaVar.e = E.id;
                }
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            ama amaVar = new ama(context, this.h.H0);
            amaVar.setLayoutParams(new qe9(-1, ul.M(100.0f)));
            view = amaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new qe9(-1, a.getCurrentActionBarHeight()));
        }
        return new md9(view);
    }
}
