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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bqa implements uf9 {
    public final /* synthetic */ qpa a;
    public final /* synthetic */ qsa b;

    public bqa(qsa qsaVar, qpa qpaVar) {
        this.b = qsaVar;
        this.a = qpaVar;
    }

    @Override // uf9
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
    @Override // uf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        qsa qsaVar = this.b;
        cra craVar = qsaVar.d0;
        int i3 = 0;
        if (qsaVar.r1) {
            return false;
        }
        qpa qpaVar = this.a;
        if (qpaVar.h.getAdapter() == qsaVar.V) {
            return false;
        }
        if (!qsaVar.F1 || qpaVar.F == 11) {
            int i4 = qpaVar.F;
            if (i4 == 7 && (view2 instanceof alc)) {
                if (craVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= craVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) craVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= craVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = craVar.d.participants.participants.get(i2);
                dg9 dg9Var = (dg9) view2.getParent();
                while (true) {
                    if (i3 >= dg9Var.getChildCount()) {
                        break;
                    }
                    View childAt = dg9Var.getChildAt(i3);
                    if (RecyclerView.T(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return qsaVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof ioa)) {
                return qsaVar.R0(((ioa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof loa)) {
                return qsaVar.R0(((loa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof eoa)) {
                return qsaVar.R0(((eoa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof mz2)) {
                return qsaVar.R0((ab7) ((mz2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (qsa.m0(i4) && qsaVar.q())) && (view2 instanceof tsa)) {
                ab7 messageObject = ((tsa) view2).getMessageObject();
                if (messageObject != null) {
                    return qsaVar.R0(messageObject, view2, qpaVar.F, true);
                }
                return false;
            }
            int i5 = qpaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                qsaVar.U.E(view2);
                return true;
            }
            bra braVar = qsaVar.T;
            ArrayList arrayList = braVar.d;
            qsa qsaVar2 = braVar.f;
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
                e eVar = qsaVar2.y1;
                yxb yxbVar = qsaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / rv7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, yxbVar, qsaVar2.getContext());
                        ezb.h(cyb.A8, yxbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(gw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(qsaVar2.getContext(), false, false);
                        c8Var.k(hi6.M0(2131747453, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(rv7.p2);
                        c8Var.setOnClickListener(new pu8(braVar, (byte) 29));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(qsaVar2.getContext(), false, false);
                        c8Var2.k(hi6.M0(2131746304, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(rv7.p2);
                        c8Var2.setOnClickListener(new ue((Object) braVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, yxbVar, qsaVar2.getContext());
                ezb.h(cyb.A8, yxbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            tpa tpaVar = qpaVar.h;
            rf9 rf9Var = tpaVar.U0;
            if (rf9Var != null) {
                rf9Var.c(i, view2);
                return true;
            }
            sf9 sf9Var = tpaVar.V0;
            if (sf9Var != null) {
                sf9Var.g(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // uf9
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
