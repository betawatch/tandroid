// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lma extends gf9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ nma h;

    public lma(nma nmaVar, Context context) {
        this.h = nmaVar;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f != 1;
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

    @Override // mf9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // mf9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        long j;
        if (ig9Var.f == 0) {
            wma wmaVar = (wma) ig9Var.a;
            if (i == 1 && this.d) {
                wmaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                nma nmaVar = this.h;
                TLRPC.Dialog dialog = nmaVar.t2;
                boolean z = E != null && nmaVar.L1.h((long) E.id) >= 0;
                oma omaVar = wmaVar.b;
                int i2 = wmaVar.f;
                lf0 lf0Var = wmaVar.a;
                TextView textView = wmaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(xi7.s1(i2).A1(gi3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (we2.p0(M0)) {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        lf0Var.setImageDrawable(null);
                        long n = gi3.n(E.from_id);
                        if (gi3.D(n)) {
                            TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(n));
                            lxb.X(textView, nwb.j5, wmaVar.h);
                            omaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(sx2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            lf0Var.g(X1, omaVar);
                            lf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = xi7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            omaVar.p(M02);
                            lf0Var.g(M0, omaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        lf0Var.setImageDrawable(null);
                        lf0Var.setAnimatedEmojiDrawable(new qm(13, njc.t0, E.icon_emoji_id));
                    } else {
                        lf0Var.setAnimatedEmojiDrawable(null);
                        yr4 yr4Var = new yr4(E.icon_color);
                        l86 l86Var = new l86(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        l86Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        l86Var.i = 1.8f;
                        zo2 zo2Var = new zo2(yr4Var, l86Var, 0, 0);
                        zo2Var.x = true;
                        lf0Var.setImageDrawable(zo2Var);
                    }
                    lf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? bm.M(28.0f) : bm.M(16.0f));
                    wmaVar.d = dialog.id;
                    wmaVar.e = E.id;
                }
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            wma wmaVar = new wma(context, this.h.H0);
            wmaVar.setLayoutParams(new uf9(-1, bm.M(100.0f)));
            view = wmaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new uf9(-1, a.getCurrentActionBarHeight()));
        }
        return new re9(view);
    }
}
