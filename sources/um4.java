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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class um4 extends on9 {
    public final /* synthetic */ vm4 c;

    public um4(vm4 vm4Var) {
        this.c = vm4Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 4;
    }

    @Override // un9
    public final int b() {
        return this.c.K;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        vm4 vm4Var = this.c;
        if (i == vm4Var.R || i == vm4Var.N) {
            return 2;
        }
        if (i == vm4Var.L) {
            return 3;
        }
        if (i < vm4Var.P || i >= vm4Var.Q) {
            return (i == vm4Var.O || i == vm4Var.M) ? 5 : 0;
        }
        return 4;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        vm4 vm4Var = this.c;
        ArrayList arrayList = vm4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = vm4Var.d;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            vm4Var.T = (jm4) view;
            vm4Var.t0();
            return;
        }
        if (i2 == 2) {
            ond ondVar = (ond) view;
            if (i != vm4Var.R) {
                ondVar.setFixedSize(12);
                return;
            }
            ondVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                ondVar.setText(oo6.M0(2131750669, null));
                return;
            } else {
                ondVar.setText(oo6.M0(2131750670, null));
                return;
            }
        }
        if (i2 == 3) {
            nm4 nm4Var = (nm4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = nm4Var.n;
            j4b j4bVar = nm4Var.c;
            ImageView imageView = nm4Var.d;
            ac acVar = nm4Var.f;
            ac acVar2 = nm4Var.h;
            nm4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            j4bVar.l(str3, false);
            if (nm4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = nm4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    nm4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                nm4Var.w = f;
                mm4 mm4Var = nm4Var.e;
                mm4Var.d = f;
                mm4Var.invalidate();
                acVar.setAlpha(nm4Var.w);
                acVar2.setAlpha(nm4Var.w);
                imageView.setAlpha(nm4Var.w);
                nm4Var.n.setAlpha(1.0f - nm4Var.w);
                j4bVar.setAlpha(nm4Var.w);
                nm4Var.b.setAlpha(1.0f - nm4Var.w);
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
                dw4 dw4Var = (dw4) view;
                if (dw4Var == vm4Var.S) {
                    vm4Var.S = null;
                }
                if (i == vm4Var.M) {
                    dw4Var.b(oo6.M0(2131748791, null), false);
                    dw4Var.a("", null);
                    return;
                }
                vm4Var.S = dw4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    vm4Var.s0(false);
                    return;
                } else {
                    dw4Var.b(oo6.M0(2131750676, null), false);
                    dw4Var.a("", null);
                    return;
                }
            }
            return;
        }
        bp5 bp5Var = (bp5) view;
        Long l = (Long) vm4Var.h.get(i - vm4Var.P);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User b2 = vm4Var.getMessagesController().b2(l);
            str = b2 != null ? nee.r(b2) : null;
            str2 = null;
            chat = b2;
        } else {
            TLRPC.Chat O0 = vm4Var.getMessagesController().O0(Long.valueOf(-longValue));
            if (O0 != null) {
                str = O0.title;
                if (O0.participants_count != 0) {
                    boolean V = xg2.V(O0);
                    int i3 = O0.participants_count;
                    if (V) {
                        str2 = oo6.H(',', "Subscribers", i3);
                        chat = O0;
                    } else {
                        str2 = oo6.H(',', "Members", i3);
                        chat = O0;
                    }
                } else if (xg2.V(O0)) {
                    str2 = oo6.N0("ChannelPublic");
                    chat = O0;
                } else {
                    str2 = oo6.N0("MegaPublic");
                    chat = O0;
                }
            } else {
                str = null;
                str2 = null;
                chat = O0;
            }
        }
        if (arrayList.contains(l)) {
            bp5Var.setForbiddenCheck(false);
            bp5Var.c(vm4Var.e.contains(l), false);
        } else {
            bp5Var.setForbiddenCheck(true);
            bp5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? oo6.M0(2131750694, null) : oo6.M0(2131750662, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = xg2.V(chat) ? oo6.M0(2131750692, null) : oo6.M0(2131750681, null);
            }
        }
        bp5Var.setTag(l);
        bp5Var.d(chat, str, str2);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        vm4 vm4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new ond(vm4Var.getParentActivity());
            } else if (i == 3) {
                View tm4Var = new tm4(this, vm4Var.getParentActivity(), vm4Var);
                tm4Var.setLayoutParams(new co9(-1, -2));
                hrd.h(fqd.X5, null, tm4Var);
                view2 = tm4Var;
            } else if (i == 4) {
                View bp5Var = new bp5(vm4Var.getParentActivity(), 1, 0, false);
                hrd.h(fqd.X5, null, bp5Var);
                view = bp5Var;
            } else if (i == 5) {
                View dw4Var = new dw4(vm4Var.getParentActivity());
                hrd.h(fqd.X5, null, dw4Var);
                view = dw4Var;
            }
            return new zm9(view2);
        }
        Activity parentActivity = vm4Var.getParentActivity();
        jm4 jm4Var = new jm4(parentActivity);
        ti9 ti9Var = new ti9(parentActivity);
        ti9Var.f(R.raw.folder_share, 90, 90, null);
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.d();
        ti9Var.setImportantForAccessibility(2);
        jm4Var.addView(ti9Var, hyg.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        y7b y7bVar = new y7b(parentActivity);
        jm4Var.a = y7bVar;
        hrd.X(y7bVar, fqd.v6, null);
        y7bVar.setTextSize(1, 14.0f);
        y7bVar.setGravity(17);
        y7bVar.setLines(2);
        jm4Var.addView(y7bVar, hyg.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = jm4Var;
        view2 = view;
        return new zm9(view2);
    }
}
