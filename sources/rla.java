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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rla implements lb9 {
    public final /* synthetic */ gla a;
    public final /* synthetic */ foa b;

    public rla(foa foaVar, gla glaVar) {
        this.b = foaVar;
        this.a = glaVar;
    }

    @Override // lb9
    public final void g() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // lb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        foa foaVar = this.b;
        rma rmaVar = foaVar.d0;
        int i3 = 0;
        if (foaVar.r1) {
            return false;
        }
        gla glaVar = this.a;
        if (glaVar.h.getAdapter() == foaVar.V) {
            return false;
        }
        if (!foaVar.F1 || glaVar.F == 11) {
            int i4 = glaVar.F;
            if (i4 == 7 && (view2 instanceof agc)) {
                if (rmaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= rmaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) rmaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= rmaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = rmaVar.d.participants.participants.get(i2);
                ub9 ub9Var = (ub9) view2.getParent();
                while (true) {
                    if (i3 >= ub9Var.getChildCount()) {
                        break;
                    }
                    View childAt = ub9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return foaVar.O0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof yja)) {
                return foaVar.N0(((yja) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof bka)) {
                return foaVar.N0(((bka) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof uja)) {
                return foaVar.N0(((uja) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof zx2)) {
                return foaVar.N0((z77) ((zx2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (foa.j0(i4) && foaVar.p())) && (view2 instanceof joa)) {
                z77 messageObject = ((joa) view2).getMessageObject();
                if (messageObject != null) {
                    return foaVar.N0(messageObject, view2, glaVar.F, true);
                }
                return false;
            }
            int i5 = glaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                foaVar.U.E(view2);
                return true;
            }
            qma qmaVar = foaVar.T;
            ArrayList arrayList = qmaVar.d;
            foa foaVar2 = qmaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                ov1 ov1Var = new ov1(bundle);
                e eVar = foaVar2.y1;
                atb atbVar = foaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / or7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, atbVar, foaVar2.getContext());
                        cub.h(etb.G8, atbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(ov1Var);
                            return z;
                        }
                        a8 a8Var = new a8(foaVar2.getContext(), false, false);
                        a8Var.j(ue6.M0(2131747528, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(or7.p2);
                        a8Var.setOnClickListener(new is8(qmaVar, (byte) 25));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(foaVar2.getContext(), false, false);
                        a8Var2.j(ue6.M0(2131746379, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(or7.p2);
                        a8Var2.setOnClickListener(new zd((Object) qmaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(ov1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, atbVar, foaVar2.getContext());
                cub.h(etb.G8, atbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            jla jlaVar = glaVar.h;
            ib9 ib9Var = jlaVar.U0;
            if (ib9Var != null) {
                ib9Var.c(i, view2);
                return true;
            }
            jb9 jb9Var = jlaVar.V0;
            if (jb9Var != null) {
                jb9Var.h(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // lb9
    public final void l(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
