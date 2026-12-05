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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pna implements kd9 {
    public final /* synthetic */ ena a;
    public final /* synthetic */ bqa b;

    public pna(bqa bqaVar, ena enaVar) {
        this.b = bqaVar;
        this.a = enaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // kd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        bqa bqaVar = this.b;
        poa poaVar = bqaVar.d0;
        int i3 = 0;
        if (bqaVar.r1) {
            return false;
        }
        ena enaVar = this.a;
        if (enaVar.h.getAdapter() == bqaVar.V) {
            return false;
        }
        if (!bqaVar.F1 || enaVar.F == 11) {
            int i4 = enaVar.F;
            if (i4 == 7 && (view2 instanceof kic)) {
                if (poaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= poaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) poaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= poaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = poaVar.d.participants.participants.get(i2);
                td9 td9Var = (td9) view2.getParent();
                while (true) {
                    if (i3 >= td9Var.getChildCount()) {
                        break;
                    }
                    View childAt = td9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return bqaVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof vla)) {
                return bqaVar.R0(((vla) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof yla)) {
                return bqaVar.R0(((yla) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof qla)) {
                return bqaVar.R0(((qla) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof sy2)) {
                return bqaVar.R0((e97) ((sy2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (bqa.m0(i4) && bqaVar.q())) && (view2 instanceof fqa)) {
                e97 messageObject = ((fqa) view2).getMessageObject();
                if (messageObject != null) {
                    return bqaVar.R0(messageObject, view2, enaVar.F, true);
                }
                return false;
            }
            int i5 = enaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                bqaVar.U.E(view2);
                return true;
            }
            ooa ooaVar = bqaVar.T;
            ArrayList arrayList = ooaVar.d;
            bqa bqaVar2 = ooaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                bw1 bw1Var = new bw1(bundle);
                e eVar = bqaVar2.y1;
                hvb hvbVar = bqaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / rt7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, hvbVar, bqaVar2.getContext());
                        jwb.h(lvb.G8, hvbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(bw1Var);
                            return z;
                        }
                        b8 b8Var = new b8(bqaVar2.getContext(), false, false);
                        b8Var.j(ag6.M0(2131747485, null), R.drawable.msg_channel, null);
                        b8Var.setMinimumWidth(rt7.p2);
                        b8Var.setOnClickListener(new au8(ooaVar, (byte) 26));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                        b8 b8Var2 = new b8(bqaVar2.getContext(), false, false);
                        b8Var2.j(ag6.M0(2131746336, null), R.drawable.msg_addbot, null);
                        b8Var2.setMinimumWidth(rt7.p2);
                        b8Var2.setOnClickListener(new ie((Object) ooaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(bw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, hvbVar, bqaVar2.getContext());
                jwb.h(lvb.G8, hvbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            hna hnaVar = enaVar.h;
            hd9 hd9Var = hnaVar.U0;
            if (hd9Var != null) {
                hd9Var.c(i, view2);
                return true;
            }
            id9 id9Var = hnaVar.V0;
            if (id9Var != null) {
                id9Var.f(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // kd9
    public final void k() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = pl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // kd9
    public final void l(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = pl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
