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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gi4 extends zf9 {
    public final /* synthetic */ hi4 c;

    public gi4(hi4 hi4Var) {
        this.c = hi4Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 4;
    }

    @Override // fg9
    public final int b() {
        return this.c.H;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        hi4 hi4Var = this.c;
        if (i == hi4Var.O || i == hi4Var.K) {
            return 2;
        }
        if (i == hi4Var.I) {
            return 3;
        }
        if (i < hi4Var.M || i >= hi4Var.N) {
            return (i == hi4Var.L || i == hi4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        hi4 hi4Var = this.c;
        ArrayList arrayList = hi4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hi4Var.d;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            hi4Var.Q = (vh4) view;
            hi4Var.m0();
            return;
        }
        if (i2 == 2) {
            fvb fvbVar = (fvb) view;
            if (i != hi4Var.O) {
                fvbVar.setFixedSize(12);
                return;
            }
            fvbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                fvbVar.setText(fi6.M0(2131750705, null));
                return;
            } else {
                fvbVar.setText(fi6.M0(2131750706, null));
                return;
            }
        }
        if (i2 == 3) {
            zh4 zh4Var = (zh4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = zh4Var.n;
            sva svaVar = zh4Var.c;
            ImageView imageView = zh4Var.d;
            ac acVar = zh4Var.f;
            ac acVar2 = zh4Var.h;
            zh4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            svaVar.l(str3, false);
            if (zh4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = zh4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    zh4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                zh4Var.w = f;
                yh4 yh4Var = zh4Var.e;
                yh4Var.d = f;
                yh4Var.invalidate();
                acVar.setAlpha(zh4Var.w);
                acVar2.setAlpha(zh4Var.w);
                imageView.setAlpha(zh4Var.w);
                zh4Var.n.setAlpha(1.0f - zh4Var.w);
                svaVar.setAlpha(zh4Var.w);
                zh4Var.b.setAlpha(1.0f - zh4Var.w);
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
                hr4 hr4Var = (hr4) view;
                if (hr4Var == hi4Var.P) {
                    hi4Var.P = null;
                }
                if (i == hi4Var.J) {
                    hr4Var.b(fi6.M0(2131748870, null), false);
                    hr4Var.a("", null);
                    return;
                }
                hi4Var.P = hr4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    hi4Var.l0(false);
                    return;
                } else {
                    hr4Var.b(fi6.M0(2131750712, null), false);
                    hr4Var.a("", null);
                    return;
                }
            }
            return;
        }
        hj5 hj5Var = (hj5) view;
        Long l = (Long) hi4Var.h.get(i - hi4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = hi4Var.getMessagesController().X1(l);
            str = X1 != null ? klc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = hi4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = bf2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = fi6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = fi6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (bf2.V(M0)) {
                    str2 = fi6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = fi6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            hj5Var.setForbiddenCheck(false);
            hj5Var.c(hi4Var.e.contains(l), false);
        } else {
            hj5Var.setForbiddenCheck(true);
            hj5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? fi6.M0(2131750730, null) : fi6.M0(2131750698, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = bf2.V(chat) ? fi6.M0(2131750728, null) : fi6.M0(2131750717, null);
            }
        }
        hj5Var.setTag(l);
        hj5Var.d(chat, str, str2);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        hi4 hi4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new fvb(hi4Var.getParentActivity());
            } else if (i == 3) {
                View fi4Var = new fi4(this, hi4Var.getParentActivity(), hi4Var);
                fi4Var.setLayoutParams(new ng9(-1, -2));
                xyb.h(vxb.X5, null, fi4Var);
                view2 = fi4Var;
            } else if (i == 4) {
                View hj5Var = new hj5(hi4Var.getParentActivity(), 1, 0, false);
                xyb.h(vxb.X5, null, hj5Var);
                view = hj5Var;
            } else if (i == 5) {
                View hr4Var = new hr4(hi4Var.getParentActivity());
                xyb.h(vxb.X5, null, hr4Var);
                view = hr4Var;
            }
            return new kf9(view2);
        }
        Activity parentActivity = hi4Var.getParentActivity();
        vh4 vh4Var = new vh4(parentActivity);
        db9 db9Var = new db9(parentActivity);
        db9Var.f(R.raw.folder_share, 90, 90, null);
        db9Var.setScaleType(ImageView.ScaleType.CENTER);
        db9Var.d();
        db9Var.setImportantForAccessibility(2);
        vh4Var.addView(db9Var, x2f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        hza hzaVar = new hza(parentActivity);
        vh4Var.a = hzaVar;
        xyb.X(hzaVar, vxb.v6, null);
        hzaVar.setTextSize(1, 14.0f);
        hzaVar.setGravity(17);
        hzaVar.setLines(2);
        vh4Var.addView(hzaVar, x2f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = vh4Var;
        view2 = view;
        return new kf9(view2);
    }
}
