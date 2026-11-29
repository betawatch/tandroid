// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bha extends t99 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ dha h;

    public bha(dha dhaVar, Context context) {
        this.h = dhaVar;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f != 1;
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

    @Override // aa9
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // aa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        long j;
        if (xa9Var.f == 0) {
            nha nhaVar = (nha) xa9Var.a;
            if (i == 1 && this.d) {
                nhaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                dha dhaVar = this.h;
                TLRPC.Dialog dialog = dhaVar.x2;
                boolean z = E != null && dhaVar.P1.h((long) E.id) >= 0;
                fha fhaVar = nhaVar.b;
                int i2 = nhaVar.f;
                df0 df0Var = nhaVar.a;
                TextView textView = nhaVar.c;
                if (dialog != null) {
                    TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (N0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (N0.monoforum) {
                        j = 0;
                        textView.setText(ye7.t1(i2).B1(fh3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (de2.p0(N0)) {
                        df0Var.setAnimatedEmojiDrawable(null);
                        df0Var.setImageDrawable(null);
                        long n = fh3.n(E.from_id);
                        if (fh3.D(n)) {
                            TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(n));
                            asb.X(textView, brb.j5, nhaVar.h);
                            fhaVar.q(Y1);
                            if (Y1 != null) {
                                textView.setText(rw2.m(0, Y1.first_name, Y1.last_name));
                            } else {
                                textView.setText("");
                            }
                            df0Var.g(Y1, fhaVar);
                            df0Var.setRoundRadius(hm.L(28.0f));
                        } else {
                            TLRPC.Chat N02 = ye7.t1(i2).N0(Long.valueOf(n));
                            if (N02 != null) {
                                textView.setText(N02.title);
                            } else {
                                textView.setText("");
                            }
                            fhaVar.p(N02);
                            df0Var.g(N0, fhaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        df0Var.setImageDrawable(null);
                        df0Var.setAnimatedEmojiDrawable(new wm(13, aec.t0, E.icon_emoji_id));
                    } else {
                        df0Var.setAnimatedEmojiDrawable(null);
                        rp4 rp4Var = new rp4(E.icon_color);
                        p46 p46Var = new p46(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        p46Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        p46Var.i = 1.8f;
                        go2 go2Var = new go2(rp4Var, p46Var, 0, 0);
                        go2Var.x = true;
                        df0Var.setImageDrawable(go2Var);
                    }
                    df0Var.setRoundRadius((N0 == null || !N0.forum || z) ? hm.L(28.0f) : hm.L(16.0f));
                    nhaVar.d = dialog.id;
                    nhaVar.e = E.id;
                }
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            nha nhaVar = new nha(context, this.h.J0);
            nhaVar.setLayoutParams(new ja9(-1, hm.L(100.0f)));
            view = nhaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new ja9(-1, a.getCurrentActionBarHeight()));
        }
        return new e99(view);
    }
}
