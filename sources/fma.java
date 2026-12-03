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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fma implements cc9 {
    public final /* synthetic */ ula a;
    public final /* synthetic */ toa b;

    public fma(toa toaVar, ula ulaVar) {
        this.b = toaVar;
        this.a = ulaVar;
    }

    @Override // cc9
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ol.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        toa toaVar = this.b;
        fna fnaVar = toaVar.d0;
        int i3 = 0;
        if (toaVar.r1) {
            return false;
        }
        ula ulaVar = this.a;
        if (ulaVar.h.getAdapter() == toaVar.V) {
            return false;
        }
        if (!toaVar.F1 || ulaVar.F == 11) {
            int i4 = ulaVar.F;
            if (i4 == 7 && (view2 instanceof ugc)) {
                if (fnaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= fnaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) fnaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= fnaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = fnaVar.d.participants.participants.get(i2);
                lc9 lc9Var = (lc9) view2.getParent();
                while (true) {
                    if (i3 >= lc9Var.getChildCount()) {
                        break;
                    }
                    View childAt = lc9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return toaVar.O0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof nka)) {
                return toaVar.N0(((nka) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof qka)) {
                return toaVar.N0(((qka) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof jka)) {
                return toaVar.N0(((jka) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof sy2)) {
                return toaVar.N0((s87) ((sy2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (toa.j0(i4) && toaVar.p())) && (view2 instanceof xoa)) {
                s87 messageObject = ((xoa) view2).getMessageObject();
                if (messageObject != null) {
                    return toaVar.N0(messageObject, view2, ulaVar.F, true);
                }
                return false;
            }
            int i5 = ulaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                toaVar.U.E(view2);
                return true;
            }
            ena enaVar = toaVar.T;
            ArrayList arrayList = enaVar.d;
            toa toaVar2 = enaVar.f;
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
                e eVar = toaVar2.y1;
                rtb rtbVar = toaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ds7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, rtbVar, toaVar2.getContext());
                        uub.h(wtb.G8, rtbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(bw1Var);
                            return z;
                        }
                        a8 a8Var = new a8(toaVar2.getContext(), false, false);
                        a8Var.j(of6.M0(2131747525, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(ds7.p2);
                        a8Var.setOnClickListener(new ws8(enaVar, (byte) 25));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(toaVar2.getContext(), false, false);
                        a8Var2.j(of6.M0(2131746376, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(ds7.p2);
                        a8Var2.setOnClickListener(new he((Object) enaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(bw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, rtbVar, toaVar2.getContext());
                uub.h(wtb.G8, rtbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            xla xlaVar = ulaVar.h;
            zb9 zb9Var = xlaVar.U0;
            if (zb9Var != null) {
                zb9Var.c(i, view2);
                return true;
            }
            ac9 ac9Var = xlaVar.V0;
            if (ac9Var != null) {
                ac9Var.h(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // cc9
    public final void l(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ol.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
