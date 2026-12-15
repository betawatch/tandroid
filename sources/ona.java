// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ona extends zf9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ qna h;

    public ona(qna qnaVar, Context context) {
        this.h = qnaVar;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f != 1;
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

    @Override // fg9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // fg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        long j;
        if (bh9Var.f == 0) {
            zna znaVar = (zna) bh9Var.a;
            if (i == 1 && this.d) {
                znaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                qna qnaVar = this.h;
                TLRPC.Dialog dialog = qnaVar.t2;
                boolean z = E != null && qnaVar.L1.h((long) E.id) >= 0;
                rna rnaVar = znaVar.b;
                int i2 = znaVar.f;
                mf0 mf0Var = znaVar.a;
                TextView textView = znaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(ij7.s1(i2).A1(ri3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (bf2.p0(M0)) {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        mf0Var.setImageDrawable(null);
                        long n = ri3.n(E.from_id);
                        if (ri3.D(n)) {
                            TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(n));
                            xyb.X(textView, vxb.d5, znaVar.h);
                            rnaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(by2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            mf0Var.g(X1, rnaVar);
                            mf0Var.setRoundRadius(bm.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = ij7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            rnaVar.p(M02);
                            mf0Var.g(M0, rnaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        mf0Var.setImageDrawable(null);
                        mf0Var.setAnimatedEmojiDrawable(new qm(13, wkc.t0, E.icon_emoji_id));
                    } else {
                        mf0Var.setAnimatedEmojiDrawable(null);
                        js4 js4Var = new js4(E.icon_color);
                        f96 f96Var = new f96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        f96Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        f96Var.i = 1.8f;
                        lp2 lp2Var = new lp2(js4Var, f96Var, 0, 0);
                        lp2Var.x = true;
                        mf0Var.setImageDrawable(lp2Var);
                    }
                    mf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? bm.M(28.0f) : bm.M(16.0f));
                    znaVar.d = dialog.id;
                    znaVar.e = E.id;
                }
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            zna znaVar = new zna(context, this.h.H0);
            znaVar.setLayoutParams(new ng9(-1, bm.M(100.0f)));
            view = znaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new ng9(-1, a.getCurrentActionBarHeight()));
        }
        return new kf9(view);
    }
}
