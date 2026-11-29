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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mja implements l99 {
    public final /* synthetic */ bja a;
    public final /* synthetic */ zla b;

    public mja(zla zlaVar, bja bjaVar) {
        this.b = zlaVar;
        this.a = bjaVar;
    }

    @Override // l99
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // l99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        zla zlaVar = this.b;
        mka mkaVar = zlaVar.d0;
        int i3 = 0;
        if (zlaVar.r1) {
            return false;
        }
        bja bjaVar = this.a;
        if (bjaVar.h.getAdapter() == zlaVar.V) {
            return false;
        }
        if (!zlaVar.F1 || bjaVar.F == 11) {
            int i4 = bjaVar.F;
            if (i4 == 7 && (view2 instanceof xdc)) {
                if (mkaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= mkaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) mkaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= mkaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = mkaVar.d.participants.participants.get(i2);
                u99 u99Var = (u99) view2.getParent();
                while (true) {
                    if (i3 >= u99Var.getChildCount()) {
                        break;
                    }
                    View childAt = u99Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return zlaVar.O0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof tha)) {
                return zlaVar.N0(((tha) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof wha)) {
                return zlaVar.N0(((wha) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof pha)) {
                return zlaVar.N0(((pha) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof by2)) {
                return zlaVar.N0((s67) ((by2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (zla.j0(i4) && zlaVar.p())) && (view2 instanceof dma)) {
                s67 messageObject = ((dma) view2).getMessageObject();
                if (messageObject != null) {
                    return zlaVar.N0(messageObject, view2, bjaVar.F, true);
                }
                return false;
            }
            int i5 = bjaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                zlaVar.U.E(view2);
                return true;
            }
            lka lkaVar = zlaVar.T;
            ArrayList arrayList = lkaVar.d;
            zla zlaVar2 = lkaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                zv1 zv1Var = new zv1(bundle);
                e eVar = zlaVar2.y1;
                wqb wqbVar = zlaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / op7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, wqbVar, zlaVar2.getContext());
                        asb.h(brb.G8, wqbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(zv1Var);
                            return z;
                        }
                        a8 a8Var = new a8(zlaVar2.getContext(), false, false);
                        a8Var.j(nd6.M0(2131747506, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(op7.p2);
                        a8Var.setOnClickListener(new uo8(lkaVar, (byte) 28));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(zlaVar2.getContext(), false, false);
                        a8Var2.j(nd6.M0(2131746357, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(op7.p2);
                        a8Var2.setOnClickListener(new af((Object) lkaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(zv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, wqbVar, zlaVar2.getContext());
                asb.h(brb.G8, wqbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            eja ejaVar = bjaVar.h;
            i99 i99Var = ejaVar.U0;
            if (i99Var != null) {
                i99Var.d(i, view2);
                return true;
            }
            j99 j99Var = ejaVar.V0;
            if (j99Var != null) {
                j99Var.h(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // l99
    public final void i(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
