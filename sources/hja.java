// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hja extends tb9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ jja h;

    public hja(jja jjaVar, Context context) {
        this.h = jjaVar;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f != 1;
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

    @Override // cc9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // cc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        long j;
        if (zc9Var.f == 0) {
            sja sjaVar = (sja) zc9Var.a;
            if (i == 1 && this.d) {
                sjaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                jja jjaVar = this.h;
                TLRPC.Dialog dialog = jjaVar.t2;
                boolean z = E != null && jjaVar.L1.h((long) E.id) >= 0;
                kja kjaVar = sjaVar.b;
                int i2 = sjaVar.f;
                ne0 ne0Var = sjaVar.a;
                TextView textView = sjaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(fg7.s1(i2).A1(bh3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (ae2.p0(M0)) {
                        ne0Var.setAnimatedEmojiDrawable(null);
                        ne0Var.setImageDrawable(null);
                        long n = bh3.n(E.from_id);
                        if (bh3.D(n)) {
                            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(n));
                            cub.X(textView, etb.j5, sjaVar.h);
                            kjaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(pw2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            ne0Var.g(X1, kjaVar);
                            ne0Var.setRoundRadius(gl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            kjaVar.p(M02);
                            ne0Var.g(M0, kjaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        ne0Var.setImageDrawable(null);
                        ne0Var.setAnimatedEmojiDrawable(new vl(13, dgc.t0, E.icon_emoji_id));
                    } else {
                        ne0Var.setAnimatedEmojiDrawable(null);
                        nq4 nq4Var = new nq4(E.icon_color);
                        u56 u56Var = new u56(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        u56Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        u56Var.i = 1.8f;
                        co2 co2Var = new co2(nq4Var, u56Var, 0, 0);
                        co2Var.x = true;
                        ne0Var.setImageDrawable(co2Var);
                    }
                    ne0Var.setRoundRadius((M0 == null || !M0.forum || z) ? gl.M(28.0f) : gl.M(16.0f));
                    sjaVar.d = dialog.id;
                    sjaVar.e = E.id;
                }
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            sja sjaVar = new sja(context, this.h.H0);
            sjaVar.setLayoutParams(new lc9(-1, gl.M(100.0f)));
            view = sjaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new lc9(-1, a.getCurrentActionBarHeight()));
        }
        return new eb9(view);
    }
}
