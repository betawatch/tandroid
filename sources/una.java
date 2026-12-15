// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class una extends fg9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ wna h;

    public una(wna wnaVar, Context context) {
        this.h = wnaVar;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f != 1;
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

    @Override // lg9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // lg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        long j;
        if (hh9Var.f == 0) {
            foa foaVar = (foa) hh9Var.a;
            if (i == 1 && this.d) {
                foaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                wna wnaVar = this.h;
                TLRPC.Dialog dialog = wnaVar.t2;
                boolean z = E != null && wnaVar.L1.h((long) E.id) >= 0;
                xna xnaVar = foaVar.b;
                int i2 = foaVar.f;
                mf0 mf0Var = foaVar.a;
                TextView textView = foaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(oj7.s1(i2).A1(si3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (bf2.p0(M0)) {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        mf0Var.setImageDrawable(null);
                        long n = si3.n(E.from_id);
                        if (si3.D(n)) {
                            TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(n));
                            izb.X(textView, gyb.d5, foaVar.h);
                            xnaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(by2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            mf0Var.g(X1, xnaVar);
                            mf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = oj7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            xnaVar.p(M02);
                            mf0Var.g(M0, xnaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        mf0Var.setImageDrawable(null);
                        mf0Var.setAnimatedEmojiDrawable(new qm(13, ilc.t0, E.icon_emoji_id));
                    } else {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        ms4 ms4Var = new ms4(E.icon_color);
                        k96 k96Var = new k96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        k96Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        k96Var.i = 1.8f;
                        lp2 lp2Var = new lp2(ms4Var, k96Var, 0, 0);
                        lp2Var.x = true;
                        mf0Var.setImageDrawable(lp2Var);
                    }
                    mf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? bm.M(28.0f) : bm.M(16.0f));
                    foaVar.d = dialog.id;
                    foaVar.e = E.id;
                }
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            foa foaVar = new foa(context, this.h.H0);
            foaVar.setLayoutParams(new tg9(-1, bm.M(100.0f)));
            view = foaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new tg9(-1, a.getCurrentActionBarHeight()));
        }
        return new qf9(view);
    }
}
