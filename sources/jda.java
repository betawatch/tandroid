// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jda extends z79 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ lda h;

    public jda(lda ldaVar, Context context) {
        this.h = ldaVar;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f != 1;
    }

    public final xvb E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (xvb) this.f.get(i2);
    }

    @Override // d89
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // d89
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        long j;
        if (z89Var.f == 0) {
            uda udaVar = (uda) z89Var.a;
            if (i == 1 && this.d) {
                udaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                xvb E = E(i);
                lda ldaVar = this.h;
                krb krbVar = ldaVar.w2;
                boolean z = E != null && ldaVar.O1.h((long) E.id) >= 0;
                mda mdaVar = udaVar.b;
                int i2 = udaVar.f;
                vf0 vf0Var = udaVar.a;
                TextView textView = udaVar.c;
                if (krbVar != null) {
                    jlb O0 = rd7.w1(i2).O0(Long.valueOf(-krbVar.id));
                    if (krbVar.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (O0.monoforum) {
                        j = 0;
                        textView.setText(rd7.w1(i2).E1(pth.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (lc2.p0(O0)) {
                        vf0Var.setAnimatedEmojiDrawable(null);
                        vf0Var.setImageDrawable(null);
                        long n = pth.n(E.from_id);
                        if (pth.D(n)) {
                            w8d b2 = rd7.w1(i2).b2(Long.valueOf(n));
                            fwe.X(textView, eve.d5, udaVar.h);
                            mdaVar.p(b2);
                            if (b2 != null) {
                                textView.setText(wu2.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            vf0Var.h(b2, mdaVar);
                            vf0Var.setRoundRadius(pm.M(28.0f));
                        } else {
                            jlb O02 = rd7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            mdaVar.o(O02);
                            vf0Var.h(O0, mdaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        vf0Var.setImageDrawable(null);
                        vf0Var.setAnimatedEmojiDrawable(new en(13, yhf.w0, E.icon_emoji_id));
                    } else {
                        vf0Var.setAnimatedEmojiDrawable(null);
                        ap4 ap4Var = new ap4(E.icon_color);
                        b46 b46Var = new b46(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        b46Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        b46Var.i = 1.8f;
                        mm2 mm2Var = new mm2(ap4Var, b46Var, 0, 0);
                        mm2Var.x = true;
                        vf0Var.setImageDrawable(mm2Var);
                    }
                    vf0Var.setRoundRadius((O0 == null || !O0.forum || z) ? pm.M(28.0f) : pm.M(16.0f));
                    udaVar.d = krbVar.id;
                    udaVar.e = E.id;
                }
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            uda udaVar = new uda(context, this.h.K0);
            udaVar.setLayoutParams(new l89(-1, pm.M(100.0f)));
            view = udaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new l89(-1, a.getCurrentActionBarHeight()));
        }
        return new k79(view);
    }
}
