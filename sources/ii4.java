// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ii4 extends cg9 {
    public final /* synthetic */ ji4 c;

    public ii4(ji4 ji4Var) {
        this.c = ji4Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 4;
    }

    @Override // ig9
    public final int b() {
        return this.c.H;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        ji4 ji4Var = this.c;
        if (i == ji4Var.O || i == ji4Var.K) {
            return 2;
        }
        if (i == ji4Var.I) {
            return 3;
        }
        if (i < ji4Var.M || i >= ji4Var.N) {
            return (i == ji4Var.L || i == ji4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        ji4 ji4Var = this.c;
        ArrayList arrayList = ji4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ji4Var.d;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            ji4Var.Q = (xh4) view;
            ji4Var.m0();
            return;
        }
        if (i2 == 2) {
            mvb mvbVar = (mvb) view;
            if (i != ji4Var.O) {
                mvbVar.setFixedSize(12);
                return;
            }
            mvbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                mvbVar.setText(hi6.M0(2131750705, null));
                return;
            } else {
                mvbVar.setText(hi6.M0(2131750706, null));
                return;
            }
        }
        if (i2 == 3) {
            bi4 bi4Var = (bi4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = bi4Var.n;
            vva vvaVar = bi4Var.c;
            ImageView imageView = bi4Var.d;
            ac acVar = bi4Var.f;
            ac acVar2 = bi4Var.h;
            bi4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            vvaVar.l(str3, false);
            if (bi4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = bi4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    bi4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                bi4Var.w = f;
                ai4 ai4Var = bi4Var.e;
                ai4Var.d = f;
                ai4Var.invalidate();
                acVar.setAlpha(bi4Var.w);
                acVar2.setAlpha(bi4Var.w);
                imageView.setAlpha(bi4Var.w);
                bi4Var.n.setAlpha(1.0f - bi4Var.w);
                vvaVar.setAlpha(bi4Var.w);
                bi4Var.b.setAlpha(1.0f - bi4Var.w);
                if (str3 == null) {
                    textView.setVisibility(0);
                    imageView.setVisibility(8);
                    acVar.setVisibility(8);
                    acVar2.setVisibility(8);
                    return;
                }
                textView.setVisibility(8);
                imageView.setVisibility(0);
                acVar.setVisibility(0);
                acVar2.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                jr4 jr4Var = (jr4) view;
                if (jr4Var == ji4Var.P) {
                    ji4Var.P = null;
                }
                if (i == ji4Var.J) {
                    jr4Var.b(hi6.M0(2131748870, null), false);
                    jr4Var.a("", null);
                    return;
                }
                ji4Var.P = jr4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    ji4Var.l0(false);
                    return;
                } else {
                    jr4Var.b(hi6.M0(2131750712, null), false);
                    jr4Var.a("", null);
                    return;
                }
            }
            return;
        }
        jj5 jj5Var = (jj5) view;
        Long l = (Long) ji4Var.h.get(i - ji4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = ji4Var.getMessagesController().X1(l);
            str = X1 != null ? rlc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ji4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = bf2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = hi6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = hi6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (bf2.V(M0)) {
                    str2 = hi6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = hi6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            jj5Var.setForbiddenCheck(false);
            jj5Var.c(ji4Var.e.contains(l), false);
        } else {
            jj5Var.setForbiddenCheck(true);
            jj5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? hi6.M0(2131750730, null) : hi6.M0(2131750698, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = bf2.V(chat) ? hi6.M0(2131750728, null) : hi6.M0(2131750717, null);
            }
        }
        jj5Var.setTag(l);
        jj5Var.d(chat, str, str2);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        ji4 ji4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new mvb(ji4Var.getParentActivity());
            } else if (i == 3) {
                View hi4Var = new hi4(this, ji4Var.getParentActivity(), ji4Var);
                hi4Var.setLayoutParams(new qg9(-1, -2));
                ezb.h(cyb.X5, null, hi4Var);
                view2 = hi4Var;
            } else if (i == 4) {
                View jj5Var = new jj5(ji4Var.getParentActivity(), 1, 0, false);
                ezb.h(cyb.X5, null, jj5Var);
                view = jj5Var;
            } else if (i == 5) {
                View jr4Var = new jr4(ji4Var.getParentActivity());
                ezb.h(cyb.X5, null, jr4Var);
                view = jr4Var;
            }
            return new nf9(view2);
        }
        Activity parentActivity = ji4Var.getParentActivity();
        xh4 xh4Var = new xh4(parentActivity);
        gb9 gb9Var = new gb9(parentActivity);
        gb9Var.f(R.raw.folder_share, 90, 90, null);
        gb9Var.setScaleType(ImageView.ScaleType.CENTER);
        gb9Var.d();
        gb9Var.setImportantForAccessibility(2);
        xh4Var.addView(gb9Var, h3f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        kza kzaVar = new kza(parentActivity);
        xh4Var.a = kzaVar;
        ezb.X(kzaVar, cyb.v6, null);
        kzaVar.setTextSize(1, 14.0f);
        kzaVar.setGravity(17);
        kzaVar.setLines(2);
        xh4Var.addView(kzaVar, h3f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = xh4Var;
        view2 = view;
        return new nf9(view2);
    }
}
