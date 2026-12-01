// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gja extends sb9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ ija h;

    public gja(ija ijaVar, Context context) {
        this.h = ijaVar;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f != 1;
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

    @Override // bc9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // bc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        long j;
        if (yc9Var.f == 0) {
            rja rjaVar = (rja) yc9Var.a;
            if (i == 1 && this.d) {
                rjaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                ija ijaVar = this.h;
                TLRPC.Dialog dialog = ijaVar.t2;
                boolean z = E != null && ijaVar.L1.h((long) E.id) >= 0;
                jja jjaVar = rjaVar.b;
                int i2 = rjaVar.f;
                ne0 ne0Var = rjaVar.a;
                TextView textView = rjaVar.c;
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
                            aub.X(textView, ctb.j5, rjaVar.h);
                            jjaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(pw2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            ne0Var.g(X1, jjaVar);
                            ne0Var.setRoundRadius(gl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = fg7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            jjaVar.p(M02);
                            ne0Var.g(M0, jjaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        ne0Var.setImageDrawable(null);
                        ne0Var.setAnimatedEmojiDrawable(new vl(13, bgc.t0, E.icon_emoji_id));
                    } else {
                        ne0Var.setAnimatedEmojiDrawable(null);
                        oq4 oq4Var = new oq4(E.icon_color);
                        v56 v56Var = new v56(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        v56Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        v56Var.i = 1.8f;
                        co2 co2Var = new co2(oq4Var, v56Var, 0, 0);
                        co2Var.x = true;
                        ne0Var.setImageDrawable(co2Var);
                    }
                    ne0Var.setRoundRadius((M0 == null || !M0.forum || z) ? gl.M(28.0f) : gl.M(16.0f));
                    rjaVar.d = dialog.id;
                    rjaVar.e = E.id;
                }
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            rja rjaVar = new rja(context, this.h.H0);
            rjaVar.setLayoutParams(new kc9(-1, gl.M(100.0f)));
            view = rjaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new kc9(-1, a.getCurrentActionBarHeight()));
        }
        return new db9(view);
    }
}
