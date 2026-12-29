// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class loa extends bh9 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ noa h;

    public loa(noa noaVar, Context context) {
        this.h = noaVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f != 1;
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

    @Override // gh9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // gh9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        long j;
        if (ci9Var.f == 0) {
            woa woaVar = (woa) ci9Var.a;
            if (i == 1 && this.d) {
                woaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                noa noaVar = this.h;
                g0c g0cVar = noaVar.w2;
                boolean z = E != null && noaVar.O1.h((long) E.id) >= 0;
                ooa ooaVar = woaVar.b;
                int i2 = woaVar.f;
                cg0 cg0Var = woaVar.a;
                TextView textView = woaVar.c;
                if (g0cVar != null) {
                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-g0cVar.id));
                    if (g0cVar.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (O0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (O0.monoforum) {
                        j = 0;
                        textView.setText(mk7.w1(i2).E1(gj3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (qe2.p0(O0)) {
                        cg0Var.setAnimatedEmojiDrawable(null);
                        cg0Var.setImageDrawable(null);
                        long n = gj3.n(E.from_id);
                        if (gj3.D(n)) {
                            k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
                            ane.X(textView, yle.d5, woaVar.h);
                            ooaVar.p(b2);
                            if (b2 != null) {
                                textView.setText(jx2.m(0, b2.first_name, b2.last_name));
                            } else {
                                textView.setText("");
                            }
                            cg0Var.g(b2, ooaVar);
                            cg0Var.setRoundRadius(nm.M(28.0f));
                        } else {
                            bxb O02 = mk7.w1(i2).O0(Long.valueOf(n));
                            if (O02 != null) {
                                textView.setText(O02.title);
                            } else {
                                textView.setText("");
                            }
                            ooaVar.o(O02);
                            cg0Var.g(O0, ooaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        cg0Var.setImageDrawable(null);
                        cg0Var.setAnimatedEmojiDrawable(new cn(13, t9f.w0, E.icon_emoji_id));
                    } else {
                        cg0Var.setAnimatedEmojiDrawable(null);
                        it4 it4Var = new it4(E.icon_color);
                        r96 r96Var = new r96(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        r96Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        r96Var.i = 1.8f;
                        wo2 wo2Var = new wo2(it4Var, r96Var, 0, 0);
                        wo2Var.x = true;
                        cg0Var.setImageDrawable(wo2Var);
                    }
                    cg0Var.setRoundRadius((O0 == null || !O0.forum || z) ? nm.M(28.0f) : nm.M(16.0f));
                    woaVar.d = g0cVar.id;
                    woaVar.e = E.id;
                }
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            woa woaVar = new woa(context, this.h.K0);
            woaVar.setLayoutParams(new oh9(-1, nm.M(100.0f)));
            view = woaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new oh9(-1, a.getCurrentActionBarHeight()));
        }
        return new mg9(view);
    }
}
