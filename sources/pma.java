// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pma extends jf9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ rma h;

    public pma(rma rmaVar, Context context) {
        this.h = rmaVar;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f != 1;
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

    @Override // of9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // of9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        long j;
        if (kg9Var.f == 0) {
            bna bnaVar = (bna) kg9Var.a;
            if (i == 1 && this.d) {
                bnaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                rma rmaVar = this.h;
                yxb yxbVar = rmaVar.w2;
                boolean z = E != null && rmaVar.O1.h((long) E.id) >= 0;
                sma smaVar = bnaVar.b;
                int i2 = bnaVar.f;
                cg0 cg0Var = bnaVar.a;
                TextView textView = bnaVar.c;
                if (yxbVar != null) {
                    tub O0 = gj7.w1(i2).O0(Long.valueOf(-yxbVar.id));
                    if (yxbVar.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (O0.monoforum) {
                        j = 0;
                        textView.setText(gj7.w1(i2).E1(fj3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (pe2.p0(O0)) {
                        cg0Var.setAnimatedEmojiDrawable(null);
                        cg0Var.setImageDrawable(null);
                        long n = fj3.n(E.from_id);
                        if (fj3.D(n)) {
                            qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
                            cke.X(textView, aje.d5, bnaVar.h);
                            smaVar.p(b2);
                            if (b2 != null) {
                                textView.setText(hx2.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            cg0Var.g(b2, smaVar);
                            cg0Var.setRoundRadius(nm.M(28.0f));
                        } else {
                            tub O02 = gj7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            smaVar.o(O02);
                            cg0Var.g(O0, smaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        cg0Var.setImageDrawable(null);
                        cg0Var.setAnimatedEmojiDrawable(new cn(13, b6f.w0, E.icon_emoji_id));
                    } else {
                        cg0Var.setAnimatedEmojiDrawable(null);
                        ht4 ht4Var = new ht4(E.icon_color);
                        n96 n96Var = new n96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        n96Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        n96Var.i = 1.8f;
                        vo2 vo2Var = new vo2(ht4Var, n96Var, 0, 0);
                        vo2Var.x = true;
                        cg0Var.setImageDrawable(vo2Var);
                    }
                    cg0Var.setRoundRadius((O0 == null || !O0.forum || z) ? nm.M(28.0f) : nm.M(16.0f));
                    bnaVar.d = yxbVar.id;
                    bnaVar.e = E.id;
                }
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            bna bnaVar = new bna(context, this.h.K0);
            bnaVar.setLayoutParams(new wf9(-1, nm.M(100.0f)));
            view = bnaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new wf9(-1, a.getCurrentActionBarHeight()));
        }
        return new ue9(view);
    }
}
