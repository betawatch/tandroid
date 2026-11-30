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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lka implements ia9 {
    public final /* synthetic */ aka a;
    public final /* synthetic */ yma b;

    public lka(yma ymaVar, aka akaVar) {
        this.b = ymaVar;
        this.a = akaVar;
    }

    @Override // ia9
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // ia9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        yma ymaVar = this.b;
        lla llaVar = ymaVar.d0;
        int i3 = 0;
        if (ymaVar.r1) {
            return false;
        }
        aka akaVar = this.a;
        if (akaVar.h.getAdapter() == ymaVar.V) {
            return false;
        }
        if (!ymaVar.F1 || akaVar.F == 11) {
            int i4 = akaVar.F;
            if (i4 == 7 && (view2 instanceof tec)) {
                if (llaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= llaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) llaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= llaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = llaVar.d.participants.participants.get(i2);
                ra9 ra9Var = (ra9) view2.getParent();
                while (true) {
                    if (i3 >= ra9Var.getChildCount()) {
                        break;
                    }
                    View childAt = ra9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return ymaVar.O0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof sia)) {
                return ymaVar.N0(((sia) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof via)) {
                return ymaVar.N0(((via) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof oia)) {
                return ymaVar.N0(((oia) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof gx2)) {
                return ymaVar.N0((a77) ((gx2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (yma.j0(i4) && ymaVar.p())) && (view2 instanceof cna)) {
                a77 messageObject = ((cna) view2).getMessageObject();
                if (messageObject != null) {
                    return ymaVar.N0(messageObject, view2, akaVar.F, true);
                }
                return false;
            }
            int i5 = akaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                ymaVar.U.E(view2);
                return true;
            }
            kla klaVar = ymaVar.T;
            ArrayList arrayList = klaVar.d;
            yma ymaVar2 = klaVar.f;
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
                e eVar = ymaVar2.y1;
                trb trbVar = ymaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / lq7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, trbVar, ymaVar2.getContext());
                        vsb.h(xrb.G8, trbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(cv1Var);
                            return z;
                        }
                        a8 a8Var = new a8(ymaVar2.getContext(), false, false);
                        a8Var.j(xd6.M0(2131747530, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(lq7.p2);
                        a8Var.setOnClickListener(new cr8(klaVar, (byte) 25));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(ymaVar2.getContext(), false, false);
                        a8Var2.j(xd6.M0(2131746381, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(lq7.p2);
                        a8Var2.setOnClickListener(new ae((Object) klaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, trbVar, ymaVar2.getContext());
                vsb.h(xrb.G8, trbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            dka dkaVar = akaVar.h;
            fa9 fa9Var = dkaVar.U0;
            if (fa9Var != null) {
                fa9Var.d(i, view2);
                return true;
            }
            ga9 ga9Var = dkaVar.V0;
            if (ga9Var != null) {
                ga9Var.h(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // ia9
    public final void i(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = hl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
