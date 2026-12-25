// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hwa extends tn9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ jwa h;

    public hwa(jwa jwaVar, Context context) {
        this.h = jwaVar;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f != 1;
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

    @Override // zn9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // zn9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        long j;
        if (vo9Var.f == 0) {
            twa twaVar = (twa) vo9Var.a;
            if (i == 1 && this.d) {
                twaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                jwa jwaVar = this.h;
                TLRPC.Dialog dialog = jwaVar.w2;
                boolean z = E != null && jwaVar.O1.h((long) E.id) >= 0;
                kwa kwaVar = twaVar.b;
                int i2 = twaVar.f;
                yg0 yg0Var = twaVar.a;
                TextView textView = twaVar.c;
                if (dialog != null) {
                    TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (O0.monoforum) {
                        j = 0;
                        textView.setText(cq7.w1(i2).E1(im3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (fh2.p0(O0)) {
                        yg0Var.setAnimatedEmojiDrawable(null);
                        yg0Var.setImageDrawable(null);
                        long n = im3.n(E.from_id);
                        if (im3.D(n)) {
                            TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(n));
                            f8c.X(textView, d7c.d5, twaVar.h);
                            kwaVar.q(b2);
                            if (b2 != null) {
                                textView.setText(h03.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            yg0Var.g(b2, kwaVar);
                            yg0Var.setRoundRadius(cn.M(28.0f));
                        } else {
                            TLRPC.Chat O02 = cq7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            kwaVar.p(O02);
                            yg0Var.g(O0, kwaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        yg0Var.setImageDrawable(null);
                        yg0Var.setAnimatedEmojiDrawable(new rn(13, yuc.w0, E.icon_emoji_id));
                    } else {
                        yg0Var.setAnimatedEmojiDrawable(null);
                        kx4 kx4Var = new kx4(E.icon_color);
                        uf6 uf6Var = new uf6(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        uf6Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        uf6Var.i = 1.8f;
                        qr2 qr2Var = new qr2(kx4Var, uf6Var, 0, 0);
                        qr2Var.x = true;
                        yg0Var.setImageDrawable(qr2Var);
                    }
                    yg0Var.setRoundRadius((O0 == null || !O0.forum || z) ? cn.M(28.0f) : cn.M(16.0f));
                    twaVar.d = dialog.id;
                    twaVar.e = E.id;
                }
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            twa twaVar = new twa(context, this.h.K0);
            twaVar.setLayoutParams(new ho9(-1, cn.M(100.0f)));
            view = twaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new ho9(-1, a.getCurrentActionBarHeight()));
        }
        return new en9(view);
    }
}
