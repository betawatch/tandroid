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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class eqa implements xf9 {
    public final /* synthetic */ tpa a;
    public final /* synthetic */ tsa b;

    public eqa(tsa tsaVar, tpa tpaVar) {
        this.b = tsaVar;
        this.a = tpaVar;
    }

    @Override // xf9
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
    @Override // xf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        tsa tsaVar = this.b;
        fra fraVar = tsaVar.d0;
        int i3 = 0;
        if (tsaVar.r1) {
            return false;
        }
        tpa tpaVar = this.a;
        if (tpaVar.h.getAdapter() == tsaVar.V) {
            return false;
        }
        if (!tsaVar.F1 || tpaVar.F == 11) {
            int i4 = tpaVar.F;
            if (i4 == 7 && (view2 instanceof elc)) {
                if (fraVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= fraVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) fraVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= fraVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = fraVar.d.participants.participants.get(i2);
                gg9 gg9Var = (gg9) view2.getParent();
                while (true) {
                    if (i3 >= gg9Var.getChildCount()) {
                        break;
                    }
                    View childAt = gg9Var.getChildAt(i3);
                    if (RecyclerView.T(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return tsaVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof loa)) {
                return tsaVar.R0(((loa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof ooa)) {
                return tsaVar.R0(((ooa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof hoa)) {
                return tsaVar.R0(((hoa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof mz2)) {
                return tsaVar.R0((db7) ((mz2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (tsa.m0(i4) && tsaVar.q())) && (view2 instanceof wsa)) {
                db7 messageObject = ((wsa) view2).getMessageObject();
                if (messageObject != null) {
                    return tsaVar.R0(messageObject, view2, tpaVar.F, true);
                }
                return false;
            }
            int i5 = tpaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                tsaVar.U.E(view2);
                return true;
            }
            era eraVar = tsaVar.T;
            ArrayList arrayList = eraVar.d;
            tsa tsaVar2 = eraVar.f;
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
                e eVar = tsaVar2.y1;
                cyb cybVar = tsaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / uv7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, cybVar, tsaVar2.getContext());
                        izb.h(gyb.A8, cybVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(gw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(tsaVar2.getContext(), false, false);
                        c8Var.k(ki6.M0(2131747453, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(uv7.p2);
                        c8Var.setOnClickListener(new su8(eraVar, (byte) 29));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(tsaVar2.getContext(), false, false);
                        c8Var2.k(ki6.M0(2131746304, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(uv7.p2);
                        c8Var2.setOnClickListener(new ue((Object) eraVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, cybVar, tsaVar2.getContext());
                izb.h(gyb.A8, cybVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            wpa wpaVar = tpaVar.h;
            uf9 uf9Var = wpaVar.U0;
            if (uf9Var != null) {
                uf9Var.c(i, view2);
                return true;
            }
            vf9 vf9Var = wpaVar.V0;
            if (vf9Var != null) {
                vf9Var.g(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // xf9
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
