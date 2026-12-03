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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gma implements dc9 {
    public final /* synthetic */ vla a;
    public final /* synthetic */ uoa b;

    public gma(uoa uoaVar, vla vlaVar) {
        this.b = uoaVar;
        this.a = vlaVar;
    }

    @Override // dc9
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
    @Override // dc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        uoa uoaVar = this.b;
        gna gnaVar = uoaVar.d0;
        int i3 = 0;
        if (uoaVar.r1) {
            return false;
        }
        vla vlaVar = this.a;
        if (vlaVar.h.getAdapter() == uoaVar.V) {
            return false;
        }
        if (!uoaVar.F1 || vlaVar.F == 11) {
            int i4 = vlaVar.F;
            if (i4 == 7 && (view2 instanceof vgc)) {
                if (gnaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= gnaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) gnaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= gnaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = gnaVar.d.participants.participants.get(i2);
                mc9 mc9Var = (mc9) view2.getParent();
                while (true) {
                    if (i3 >= mc9Var.getChildCount()) {
                        break;
                    }
                    View childAt = mc9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return uoaVar.O0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof oka)) {
                return uoaVar.N0(((oka) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof rka)) {
                return uoaVar.N0(((rka) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof kka)) {
                return uoaVar.N0(((kka) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof sy2)) {
                return uoaVar.N0((t87) ((sy2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (uoa.j0(i4) && uoaVar.p())) && (view2 instanceof yoa)) {
                t87 messageObject = ((yoa) view2).getMessageObject();
                if (messageObject != null) {
                    return uoaVar.N0(messageObject, view2, vlaVar.F, true);
                }
                return false;
            }
            int i5 = vlaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                uoaVar.U.E(view2);
                return true;
            }
            fna fnaVar = uoaVar.T;
            ArrayList arrayList = fnaVar.d;
            uoa uoaVar2 = fnaVar.f;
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
                e eVar = uoaVar2.y1;
                stb stbVar = uoaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / es7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, stbVar, uoaVar2.getContext());
                        vub.h(xtb.G8, stbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(bw1Var);
                            return z;
                        }
                        a8 a8Var = new a8(uoaVar2.getContext(), false, false);
                        a8Var.j(pf6.M0(2131747525, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(es7.p2);
                        a8Var.setOnClickListener(new xs8(fnaVar, (byte) 25));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(uoaVar2.getContext(), false, false);
                        a8Var2.j(pf6.M0(2131746376, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(es7.p2);
                        a8Var2.setOnClickListener(new he((Object) fnaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(bw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, stbVar, uoaVar2.getContext());
                vub.h(xtb.G8, stbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            yla ylaVar = vlaVar.h;
            ac9 ac9Var = ylaVar.U0;
            if (ac9Var != null) {
                ac9Var.c(i, view2);
                return true;
            }
            bc9 bc9Var = ylaVar.V0;
            if (bc9Var != null) {
                bc9Var.h(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // dc9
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
