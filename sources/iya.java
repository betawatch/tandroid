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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iya implements gn9 {
    public final /* synthetic */ zxa a;
    public final /* synthetic */ t0b b;

    public iya(t0b t0bVar, zxa zxaVar) {
        this.b = t0bVar;
        this.a = zxaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0219  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        t0b t0bVar = this.b;
        hza hzaVar = t0bVar.Q;
        int i3 = 0;
        if (t0bVar.s0()) {
            return false;
        }
        zxa zxaVar = this.a;
        if (zxaVar.h.getAdapter() == t0bVar.L) {
            return false;
        }
        if (!t0bVar.r1 || zxaVar.y == 11) {
            int i4 = zxaVar.y;
            if (i4 == 7 && (view2 instanceof xde)) {
                if (hzaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= hzaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) hzaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= hzaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = hzaVar.d.participants.participants.get(i2);
                pn9 pn9Var = (pn9) view2.getParent();
                while (true) {
                    if (i3 >= pn9Var.getChildCount()) {
                        break;
                    }
                    View childAt = pn9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return t0bVar.U0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof rwa)) {
                return t0bVar.T0(((rwa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof uwa)) {
                return t0bVar.T0(((uwa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof nwa)) {
                return t0bVar.T0(((nwa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof k13)) {
                return t0bVar.T0((hh7) ((k13) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (t0b.m0(i4) && t0bVar.p())) && (view2 instanceof w0b)) {
                hh7 messageObject = ((w0b) view2).getMessageObject();
                if (messageObject != null) {
                    return t0bVar.T0(messageObject, view2, zxaVar.y, true);
                }
                return false;
            }
            int i5 = zxaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                t0bVar.K.E(view2);
                return true;
            }
            gza gzaVar = t0bVar.J;
            ArrayList arrayList = gzaVar.d;
            t0b t0bVar2 = gzaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                qx1 qx1Var = new qx1(bundle);
                e eVar = t0bVar2.k1;
                bqd bqdVar = t0bVar2.u1;
                if (eVar instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) eVar;
                    if (profileActivity.X != null) {
                        int measuredWidth = (int) (profileActivity.fragmentView.getMeasuredWidth() / 6.0f);
                        z = true;
                        int measuredHeight = (int) (profileActivity.fragmentView.getMeasuredHeight() / 6.0f);
                        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.scale(0.16666667f, 0.16666667f);
                        profileActivity.fragmentView.draw(canvas);
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / q28.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, bqdVar, t0bVar2.getContext());
                        hrd.h(fqd.A8, bqdVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(qx1Var);
                            return z;
                        }
                        c8 c8Var = new c8(t0bVar2.getContext(), false, false);
                        c8Var.k(oo6.M0(2131747376, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(q28.p2);
                        c8Var.setOnClickListener(new nsa(gzaVar, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(t0bVar2.getContext(), false, false);
                        c8Var2.k(oo6.M0(2131746226, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(q28.p2);
                        c8Var2.setOnClickListener(new vf((Object) gzaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(qx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, bqdVar, t0bVar2.getContext());
                hrd.h(fqd.A8, bqdVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            cya cyaVar = zxaVar.h;
            dn9 dn9Var = cyaVar.X0;
            if (dn9Var != null) {
                dn9Var.e(i, view2);
                return true;
            }
            en9 en9Var = cyaVar.Y0;
            if (en9Var != null) {
                en9Var.d(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // gn9
    public final void g() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = an.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // gn9
    public final void j(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = an.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
