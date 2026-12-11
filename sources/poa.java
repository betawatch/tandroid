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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class poa implements pe9 {
    public final /* synthetic */ eoa a;
    public final /* synthetic */ era b;

    public poa(era eraVar, eoa eoaVar) {
        this.b = eraVar;
        this.a = eoaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0215  */
    @Override // pe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        era eraVar = this.b;
        qpa qpaVar = eraVar.d0;
        int i3 = 0;
        if (eraVar.r1) {
            return false;
        }
        eoa eoaVar = this.a;
        if (eoaVar.h.getAdapter() == eraVar.V) {
            return false;
        }
        if (!eraVar.F1 || eoaVar.F == 11) {
            int i4 = eoaVar.F;
            if (i4 == 7 && (view2 instanceof ajc)) {
                if (qpaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= qpaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) qpaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= qpaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = qpaVar.d.participants.participants.get(i2);
                ye9 ye9Var = (ye9) view2.getParent();
                while (true) {
                    if (i3 >= ye9Var.getChildCount()) {
                        break;
                    }
                    View childAt = ye9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return eraVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof wma)) {
                return eraVar.R0(((wma) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof zma)) {
                return eraVar.R0(((zma) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof rma)) {
                return eraVar.R0(((rma) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof zy2)) {
                return eraVar.R0((ca7) ((zy2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (era.m0(i4) && eraVar.q())) && (view2 instanceof hra)) {
                ca7 messageObject = ((hra) view2).getMessageObject();
                if (messageObject != null) {
                    return eraVar.R0(messageObject, view2, eoaVar.F, true);
                }
                return false;
            }
            int i5 = eoaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                eraVar.U.E(view2);
                return true;
            }
            ppa ppaVar = eraVar.T;
            ArrayList arrayList = ppaVar.d;
            era eraVar2 = ppaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                hw1 hw1Var = new hw1(bundle);
                e eVar = eraVar2.y1;
                ewb ewbVar = eraVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ru7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, ewbVar, eraVar2.getContext());
                        hxb.h(jwb.G8, ewbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(hw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(eraVar2.getContext(), false, false);
                        c8Var.k(jh6.M0(2131747469, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(ru7.p2);
                        c8Var.setOnClickListener(new opa(ppaVar, (byte) 0));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(eraVar2.getContext(), false, false);
                        c8Var2.k(jh6.M0(2131746320, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(ru7.p2);
                        c8Var2.setOnClickListener(new te((Object) ppaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(hw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, ewbVar, eraVar2.getContext());
                hxb.h(jwb.G8, ewbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            hoa hoaVar = eoaVar.h;
            me9 me9Var = hoaVar.U0;
            if (me9Var != null) {
                me9Var.d(i, view2);
                return true;
            }
            ne9 ne9Var = hoaVar.V0;
            if (ne9Var != null) {
                ne9Var.c(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // pe9
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = am.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // pe9
    public final void n(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = am.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
