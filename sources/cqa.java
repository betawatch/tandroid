// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cqa implements vf9 {
    public final /* synthetic */ rpa a;
    public final /* synthetic */ rsa b;

    public cqa(rsa rsaVar, rpa rpaVar) {
        this.b = rsaVar;
        this.a = rpaVar;
    }

    @Override // vf9
    public final void e() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        rsa rsaVar = this.b;
        dra draVar = rsaVar.d0;
        int i3 = 0;
        if (rsaVar.r1) {
            return false;
        }
        rpa rpaVar = this.a;
        if (rpaVar.h.getAdapter() == rsaVar.V) {
            return false;
        }
        if (!rsaVar.F1 || rpaVar.F == 11) {
            int i4 = rpaVar.F;
            if (i4 == 7 && (view2 instanceof clc)) {
                if (draVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= draVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) draVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= draVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = draVar.d.participants.participants.get(i2);
                eg9 eg9Var = (eg9) view2.getParent();
                while (true) {
                    if (i3 >= eg9Var.getChildCount()) {
                        break;
                    }
                    View childAt = eg9Var.getChildAt(i3);
                    if (RecyclerView.T(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return rsaVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof joa)) {
                return rsaVar.R0(((joa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof moa)) {
                return rsaVar.R0(((moa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof foa)) {
                return rsaVar.R0(((foa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof mz2)) {
                return rsaVar.R0((bb7) ((mz2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (rsa.m0(i4) && rsaVar.q())) && (view2 instanceof usa)) {
                bb7 messageObject = ((usa) view2).getMessageObject();
                if (messageObject != null) {
                    return rsaVar.R0(messageObject, view2, rpaVar.F, true);
                }
                return false;
            }
            int i5 = rpaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                rsaVar.U.E(view2);
                return true;
            }
            cra craVar = rsaVar.T;
            ArrayList arrayList = craVar.d;
            rsa rsaVar2 = craVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                gw1 gw1Var = new gw1(bundle);
                e eVar = rsaVar2.y1;
                ayb aybVar = rsaVar2.I1;
                if (eVar instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) eVar;
                    if (profileActivity.U != null) {
                        int measuredWidth = (int) (profileActivity.fragmentView.getMeasuredWidth() / 6.0f);
                        z = true;
                        int measuredHeight = (int) (profileActivity.fragmentView.getMeasuredHeight() / 6.0f);
                        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.scale(0.16666667f, 0.16666667f);
                        profileActivity.fragmentView.draw(canvas);
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / sv7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, aybVar, rsaVar2.getContext());
                        gzb.h(eyb.A8, aybVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(gw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(rsaVar2.getContext(), false, false);
                        c8Var.k(ii6.M0(2131747453, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(sv7.p2);
                        c8Var.setOnClickListener(new qu8(craVar, (byte) 29));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(rsaVar2.getContext(), false, false);
                        c8Var2.k(ii6.M0(2131746304, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(sv7.p2);
                        c8Var2.setOnClickListener(new ue((Object) craVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, aybVar, rsaVar2.getContext());
                gzb.h(eyb.A8, aybVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            upa upaVar = rpaVar.h;
            sf9 sf9Var = upaVar.U0;
            if (sf9Var != null) {
                sf9Var.c(i, view2);
                return true;
            }
            tf9 tf9Var = upaVar.V0;
            if (tf9Var != null) {
                tf9Var.g(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // vf9
    public final void h(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
