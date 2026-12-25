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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qya implements ln9 {
    public final /* synthetic */ hya a;
    public final /* synthetic */ a1b b;

    public qya(a1b a1bVar, hya hyaVar) {
        this.b = a1bVar;
        this.a = hyaVar;
    }

    @Override // ln9
    public final void e() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = cn.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0219  */
    @Override // ln9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        a1b a1bVar = this.b;
        oza ozaVar = a1bVar.Q;
        int i3 = 0;
        if (a1bVar.s0()) {
            return false;
        }
        hya hyaVar = this.a;
        if (hyaVar.h.getAdapter() == a1bVar.L) {
            return false;
        }
        if (!a1bVar.r1 || hyaVar.y == 11) {
            int i4 = hyaVar.y;
            if (i4 == 7 && (view2 instanceof vuc)) {
                if (ozaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= ozaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) ozaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= ozaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = ozaVar.d.participants.participants.get(i2);
                un9 un9Var = (un9) view2.getParent();
                while (true) {
                    if (i3 >= un9Var.getChildCount()) {
                        break;
                    }
                    View childAt = un9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return a1bVar.U0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof zwa)) {
                return a1bVar.T0(((zwa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof cxa)) {
                return a1bVar.T0(((cxa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof vwa)) {
                return a1bVar.T0(((vwa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof r13)) {
                return a1bVar.T0((qh7) ((r13) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (a1b.m0(i4) && a1bVar.p())) && (view2 instanceof d1b)) {
                qh7 messageObject = ((d1b) view2).getMessageObject();
                if (messageObject != null) {
                    return a1bVar.T0(messageObject, view2, hyaVar.y, true);
                }
                return false;
            }
            int i5 = hyaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                a1bVar.K.E(view2);
                return true;
            }
            nza nzaVar = a1bVar.J;
            ArrayList arrayList = nzaVar.d;
            a1b a1bVar2 = nzaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                wx1 wx1Var = new wx1(bundle);
                e eVar = a1bVar2.k1;
                z6c z6cVar = a1bVar2.u1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / v28.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, z6cVar, a1bVar2.getContext());
                        f8c.h(d7c.A8, z6cVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(wx1Var);
                            return z;
                        }
                        c8 c8Var = new c8(a1bVar2.getContext(), false, false);
                        c8Var.k(uo6.M0(2131747376, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(v28.p2);
                        c8Var.setOnClickListener(new usa(nzaVar, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(a1bVar2.getContext(), false, false);
                        c8Var2.k(uo6.M0(2131746226, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(v28.p2);
                        c8Var2.setOnClickListener(new wf((Object) nzaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(wx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, z6cVar, a1bVar2.getContext());
                f8c.h(d7c.A8, z6cVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            kya kyaVar = hyaVar.h;
            in9 in9Var = kyaVar.X0;
            if (in9Var != null) {
                in9Var.d(i, view2);
                return true;
            }
            jn9 jn9Var = kyaVar.Y0;
            if (jn9Var != null) {
                jn9Var.f(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // ln9
    public final void j(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = cn.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
