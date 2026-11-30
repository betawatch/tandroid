// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bia extends qa9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ dia h;

    public bia(dia diaVar, Context context) {
        this.h = diaVar;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f != 1;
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

    @Override // xa9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // xa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        long j;
        if (ub9Var.f == 0) {
            mia miaVar = (mia) ub9Var.a;
            if (i == 1 && this.d) {
                miaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                dia diaVar = this.h;
                TLRPC.Dialog dialog = diaVar.x2;
                boolean z = E != null && diaVar.P1.h((long) E.id) >= 0;
                eia eiaVar = miaVar.b;
                int i2 = miaVar.f;
                de0 de0Var = miaVar.a;
                TextView textView = miaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(ef7.s1(i2).A1(ig3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (gd2.p0(M0)) {
                        de0Var.setAnimatedEmojiDrawable(null);
                        de0Var.setImageDrawable(null);
                        long n = ig3.n(E.from_id);
                        if (ig3.D(n)) {
                            TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(n));
                            vsb.X(textView, xrb.j5, miaVar.h);
                            eiaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(wv2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            de0Var.g(X1, eiaVar);
                            de0Var.setRoundRadius(hl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = ef7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            eiaVar.p(M02);
                            de0Var.g(M0, eiaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        de0Var.setImageDrawable(null);
                        de0Var.setAnimatedEmojiDrawable(new wl(13, wec.t0, E.icon_emoji_id));
                    } else {
                        de0Var.setAnimatedEmojiDrawable(null);
                        rp4 rp4Var = new rp4(E.icon_color);
                        x46 x46Var = new x46(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        x46Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        x46Var.i = 1.8f;
                        jn2 jn2Var = new jn2(rp4Var, x46Var, 0, 0);
                        jn2Var.x = true;
                        de0Var.setImageDrawable(jn2Var);
                    }
                    de0Var.setRoundRadius((M0 == null || !M0.forum || z) ? hl.M(28.0f) : hl.M(16.0f));
                    miaVar.d = dialog.id;
                    miaVar.e = E.id;
                }
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            mia miaVar = new mia(context, this.h.J0);
            miaVar.setLayoutParams(new gb9(-1, hl.M(100.0f)));
            view = miaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new gb9(-1, a.getCurrentActionBarHeight()));
        }
        return new ba9(view);
    }
}
