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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fja implements c99 {
    public final /* synthetic */ uia a;
    public final /* synthetic */ sla b;

    public fja(sla slaVar, uia uiaVar) {
        this.b = slaVar;
        this.a = uiaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // c99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        sla slaVar = this.b;
        fka fkaVar = slaVar.d0;
        int i3 = 0;
        if (slaVar.r1) {
            return false;
        }
        uia uiaVar = this.a;
        if (uiaVar.h.getAdapter() == slaVar.V) {
            return false;
        }
        if (!slaVar.F1 || uiaVar.F == 11) {
            int i4 = uiaVar.F;
            if (i4 == 7 && (view2 instanceof mdc)) {
                if (fkaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= fkaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) fkaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= fkaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = fkaVar.d.participants.participants.get(i2);
                l99 l99Var = (l99) view2.getParent();
                while (true) {
                    if (i3 >= l99Var.getChildCount()) {
                        break;
                    }
                    View childAt = l99Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return slaVar.O0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof mha)) {
                return slaVar.N0(((mha) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof pha)) {
                return slaVar.N0(((pha) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof iha)) {
                return slaVar.N0(((iha) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof ex2)) {
                return slaVar.N0((y57) ((ex2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (sla.j0(i4) && slaVar.p())) && (view2 instanceof vla)) {
                y57 messageObject = ((vla) view2).getMessageObject();
                if (messageObject != null) {
                    return slaVar.N0(messageObject, view2, uiaVar.F, true);
                }
                return false;
            }
            int i5 = uiaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                slaVar.U.E(view2);
                return true;
            }
            eka ekaVar = slaVar.T;
            ArrayList arrayList = ekaVar.d;
            sla slaVar2 = ekaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                cv1 cv1Var = new cv1(bundle);
                e eVar = slaVar2.y1;
                kqb kqbVar = slaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ep7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, kqbVar, slaVar2.getContext());
                        nrb.h(pqb.G8, kqbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(cv1Var);
                            return z;
                        }
                        a8 a8Var = new a8(slaVar2.getContext(), false, false);
                        a8Var.j(sc6.M0(2131747530, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(ep7.p2);
                        a8Var.setOnClickListener(new up8(ekaVar, (byte) 25));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(slaVar2.getContext(), false, false);
                        a8Var2.j(sc6.M0(2131746381, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(ep7.p2);
                        a8Var2.setOnClickListener(new zd((Object) ekaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, kqbVar, slaVar2.getContext());
                nrb.h(pqb.G8, kqbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            xia xiaVar = uiaVar.h;
            z89 z89Var = xiaVar.U0;
            if (z89Var != null) {
                z89Var.e(i, view2);
                return true;
            }
            a99 a99Var = xiaVar.V0;
            if (a99Var != null) {
                a99Var.d(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // c99
    public final void f() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // c99
    public final void h(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
