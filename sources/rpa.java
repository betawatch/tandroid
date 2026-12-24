// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rpa extends ai9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ tpa h;

    public rpa(tpa tpaVar, Context context) {
        this.h = tpaVar;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f != 1;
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

    @Override // gi9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // gi9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        long j;
        if (cj9Var.f == 0) {
            dqa dqaVar = (dqa) cj9Var.a;
            if (i == 1 && this.d) {
                dqaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                tpa tpaVar = this.h;
                TLRPC.Dialog dialog = tpaVar.t2;
                boolean z = E != null && tpaVar.L1.h((long) E.id) >= 0;
                upa upaVar = dqaVar.b;
                int i2 = dqaVar.f;
                mf0 mf0Var = dqaVar.a;
                TextView textView = dqaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(pk7.u1(i2).C1(qi3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (bf2.p0(M0)) {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        mf0Var.setImageDrawable(null);
                        long n = qi3.n(E.from_id);
                        if (qi3.D(n)) {
                            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(n));
                            r1c.X(textView, p0c.d5, dqaVar.h);
                            upaVar.q(Z1);
                            if (Z1 != null) {
                                textView.setText(yx2.m(0, Z1.first_name, Z1.last_name));
                            } else {
                                textView.setText("");
                            }
                            mf0Var.g(Z1, upaVar);
                            mf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = pk7.u1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            upaVar.p(M02);
                            mf0Var.g(M0, upaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        mf0Var.setImageDrawable(null);
                        mf0Var.setAnimatedEmojiDrawable(new qm(13, znc.t0, E.icon_emoji_id));
                    } else {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        ms4 ms4Var = new ms4(E.icon_color);
                        w96 w96Var = new w96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        w96Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        w96Var.i = 1.8f;
                        jp2 jp2Var = new jp2(ms4Var, w96Var, 0, 0);
                        jp2Var.x = true;
                        mf0Var.setImageDrawable(jp2Var);
                    }
                    mf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? bm.M(28.0f) : bm.M(16.0f));
                    dqaVar.d = dialog.id;
                    dqaVar.e = E.id;
                }
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            dqa dqaVar = new dqa(context, this.h.H0);
            dqaVar.setLayoutParams(new oi9(-1, bm.M(100.0f)));
            view = dqaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new oi9(-1, a.getCurrentActionBarHeight()));
        }
        return new lh9(view);
    }
}
