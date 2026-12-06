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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class boa implements td9 {
    public final /* synthetic */ qna a;
    public final /* synthetic */ oqa b;

    public boa(oqa oqaVar, qna qnaVar) {
        this.b = oqaVar;
        this.a = qnaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // td9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        oqa oqaVar = this.b;
        bpa bpaVar = oqaVar.d0;
        int i3 = 0;
        if (oqaVar.r1) {
            return false;
        }
        qna qnaVar = this.a;
        if (qnaVar.h.getAdapter() == oqaVar.V) {
            return false;
        }
        if (!oqaVar.F1 || qnaVar.F == 11) {
            int i4 = qnaVar.F;
            if (i4 == 7 && (view2 instanceof ric)) {
                if (bpaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= bpaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) bpaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= bpaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = bpaVar.d.participants.participants.get(i2);
                ce9 ce9Var = (ce9) view2.getParent();
                while (true) {
                    if (i3 >= ce9Var.getChildCount()) {
                        break;
                    }
                    View childAt = ce9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return oqaVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof hma)) {
                return oqaVar.R0(((hma) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof kma)) {
                return oqaVar.R0(((kma) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof cma)) {
                return oqaVar.R0(((cma) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof xy2)) {
                return oqaVar.R0((k97) ((xy2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (oqa.m0(i4) && oqaVar.q())) && (view2 instanceof sqa)) {
                k97 messageObject = ((sqa) view2).getMessageObject();
                if (messageObject != null) {
                    return oqaVar.R0(messageObject, view2, qnaVar.F, true);
                }
                return false;
            }
            int i5 = qnaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                oqaVar.U.E(view2);
                return true;
            }
            apa apaVar = oqaVar.T;
            ArrayList arrayList = apaVar.d;
            oqa oqaVar2 = apaVar.f;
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
                e eVar = oqaVar2.y1;
                nvb nvbVar = oqaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / yt7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, nvbVar, oqaVar2.getContext());
                        qwb.h(svb.G8, nvbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(gw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(oqaVar2.getContext(), false, false);
                        c8Var.k(fg6.M0(2131747486, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(yt7.p2);
                        c8Var.setOnClickListener(new gu8(apaVar, (byte) 26));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(oqaVar2.getContext(), false, false);
                        c8Var2.k(fg6.M0(2131746337, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(yt7.p2);
                        c8Var2.setOnClickListener(new oe((Object) apaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, nvbVar, oqaVar2.getContext());
                qwb.h(svb.G8, nvbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            tna tnaVar = qnaVar.h;
            qd9 qd9Var = tnaVar.U0;
            if (qd9Var != null) {
                qd9Var.d(i, view2);
                return true;
            }
            rd9 rd9Var = tnaVar.V0;
            if (rd9Var != null) {
                rd9Var.c(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // td9
    public final void j() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ul.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // td9
    public final void o(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = ul.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
