// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ema extends xe9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ gma h;

    public ema(gma gmaVar, Context context) {
        this.h = gmaVar;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f != 1;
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

    @Override // df9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // df9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        long j;
        if (zf9Var.f == 0) {
            pma pmaVar = (pma) zf9Var.a;
            if (i == 1 && this.d) {
                pmaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                gma gmaVar = this.h;
                TLRPC.Dialog dialog = gmaVar.t2;
                boolean z = E != null && gmaVar.L1.h((long) E.id) >= 0;
                hma hmaVar = pmaVar.b;
                int i2 = pmaVar.f;
                lf0 lf0Var = pmaVar.a;
                TextView textView = pmaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(li7.s1(i2).A1(fi3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (ve2.p0(M0)) {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        lf0Var.setImageDrawable(null);
                        long n = fi3.n(E.from_id);
                        if (fi3.D(n)) {
                            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(n));
                            hxb.X(textView, jwb.j5, pmaVar.h);
                            hmaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(px2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            lf0Var.g(X1, hmaVar);
                            lf0Var.setRoundRadius(am.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = li7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            hmaVar.p(M02);
                            lf0Var.g(M0, hmaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        lf0Var.setImageDrawable(null);
                        lf0Var.setAnimatedEmojiDrawable(new pm(13, djc.t0, E.icon_emoji_id));
                    } else {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        wr4 wr4Var = new wr4(E.icon_color);
                        j86 j86Var = new j86(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        j86Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        j86Var.i = 1.8f;
                        zo2 zo2Var = new zo2(wr4Var, j86Var, 0, 0);
                        zo2Var.x = true;
                        lf0Var.setImageDrawable(zo2Var);
                    }
                    lf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? am.M(28.0f) : am.M(16.0f));
                    pmaVar.d = dialog.id;
                    pmaVar.e = E.id;
                }
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            pma pmaVar = new pma(context, this.h.H0);
            pmaVar.setLayoutParams(new lf9(-1, am.M(100.0f)));
            view = pmaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new lf9(-1, a.getCurrentActionBarHeight()));
        }
        return new ie9(view);
    }
}
