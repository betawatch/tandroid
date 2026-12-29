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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qqa implements tg9 {
    public final /* synthetic */ hqa a;
    public final /* synthetic */ nsa b;

    public qqa(nsa nsaVar, hqa hqaVar) {
        this.b = nsaVar;
        this.a = hqaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0219  */
    @Override // tg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        nsa nsaVar = this.b;
        cra craVar = nsaVar.Q;
        int i3 = 0;
        if (nsaVar.t0()) {
            return false;
        }
        hqa hqaVar = this.a;
        if (hqaVar.h.getAdapter() == nsaVar.L) {
            return false;
        }
        if (!nsaVar.r1 || hqaVar.y == 11) {
            int i4 = hqaVar.y;
            if (i4 == 7 && (view2 instanceof q9f)) {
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
                ch9 ch9Var = (ch9) view2.getParent();
                while (true) {
                    if (i3 >= ch9Var.getChildCount()) {
                        break;
                    }
                    View childAt = ch9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return nsaVar.V0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof cpa)) {
                return nsaVar.U0(((cpa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof fpa)) {
                return nsaVar.U0(((fpa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof yoa)) {
                return nsaVar.U0(((yoa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof sy2)) {
                return nsaVar.U0((dc7) ((sy2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (nsa.n0(i4) && nsaVar.p())) && (view2 instanceof qsa)) {
                dc7 messageObject = ((qsa) view2).getMessageObject();
                if (messageObject != null) {
                    return nsaVar.U0(messageObject, view2, hqaVar.y, true);
                }
                return false;
            }
            int i5 = hqaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                nsaVar.K.E(view2);
                return true;
            }
            bra braVar = nsaVar.J;
            ArrayList arrayList = braVar.d;
            nsa nsaVar2 = braVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof bxb;
                if (z2) {
                    bundle.putLong("chat_id", ((bxb) tLObject).id);
                } else if (tLObject instanceof k2d) {
                    bundle.putLong("user_id", ((k2d) tLObject).id);
                }
                yv1 yv1Var = new yv1(bundle);
                e eVar = nsaVar2.k1;
                ule uleVar = nsaVar2.u1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ex7.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, uleVar, nsaVar2.getContext());
                        ane.h(yle.A8, uleVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof k2d)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(yv1Var);
                            return z;
                        }
                        a8 a8Var = new a8(nsaVar2.getContext(), false, false);
                        a8Var.k(fj6.M0(2131747343, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(ex7.p2);
                        a8Var.setOnClickListener(new yka(braVar, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(nsaVar2.getContext(), false, false);
                        a8Var2.k(fj6.M0(2131746193, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(ex7.p2);
                        a8Var2.setOnClickListener(new yf((Object) braVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, uleVar, nsaVar2.getContext());
                ane.h(yle.A8, uleVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            kqa kqaVar = hqaVar.h;
            qg9 qg9Var = kqaVar.X0;
            if (qg9Var != null) {
                qg9Var.f(i, view2);
                return true;
            }
            rg9 rg9Var = kqaVar.Y0;
            if (rg9Var != null) {
                rg9Var.e(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // tg9
    public final void j() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // tg9
    public final void p(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
