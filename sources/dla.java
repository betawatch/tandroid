// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dla extends sd9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ fla h;

    public dla(fla flaVar, Context context) {
        this.h = flaVar;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f != 1;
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

    @Override // yd9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // yd9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        long j;
        if (ue9Var.f == 0) {
            ola olaVar = (ola) ue9Var.a;
            if (i == 1 && this.d) {
                olaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                fla flaVar = this.h;
                TLRPC.Dialog dialog = flaVar.t2;
                boolean z = E != null && flaVar.L1.h((long) E.id) >= 0;
                gla glaVar = olaVar.b;
                int i2 = olaVar.f;
                bf0 bf0Var = olaVar.a;
                TextView textView = olaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(kh7.s1(i2).A1(uh3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (ne2.p0(M0)) {
                        bf0Var.setAnimatedEmojiDrawable(null);
                        bf0Var.setImageDrawable(null);
                        long n = uh3.n(E.from_id);
                        if (uh3.D(n)) {
                            TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(n));
                            jwb.X(textView, lvb.j5, olaVar.h);
                            glaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(ix2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            bf0Var.g(X1, glaVar);
                            bf0Var.setRoundRadius(pl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = kh7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            glaVar.p(M02);
                            bf0Var.g(M0, glaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        bf0Var.setImageDrawable(null);
                        bf0Var.setAnimatedEmojiDrawable(new em(13, nic.t0, E.icon_emoji_id));
                    } else {
                        bf0Var.setAnimatedEmojiDrawable(null);
                        qr4 qr4Var = new qr4(E.icon_color);
                        z66 z66Var = new z66(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        z66Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        z66Var.i = 1.8f;
                        qo2 qo2Var = new qo2(qr4Var, z66Var, 0, 0);
                        qo2Var.x = true;
                        bf0Var.setImageDrawable(qo2Var);
                    }
                    bf0Var.setRoundRadius((M0 == null || !M0.forum || z) ? pl.M(28.0f) : pl.M(16.0f));
                    olaVar.d = dialog.id;
                    olaVar.e = E.id;
                }
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            ola olaVar = new ola(context, this.h.H0);
            olaVar.setLayoutParams(new ge9(-1, pl.M(100.0f)));
            view = olaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new ge9(-1, a.getCurrentActionBarHeight()));
        }
        return new dd9(view);
    }
}
