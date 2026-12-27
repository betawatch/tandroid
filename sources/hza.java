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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hza implements fo9 {
    public final /* synthetic */ yya a;
    public final /* synthetic */ s1b b;

    public hza(s1b s1bVar, yya yyaVar) {
        this.b = s1bVar;
        this.a = yyaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0219  */
    @Override // fo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        s1b s1bVar = this.b;
        g0b g0bVar = s1bVar.Q;
        int i3 = 0;
        if (s1bVar.s0()) {
            return false;
        }
        yya yyaVar = this.a;
        if (yyaVar.h.getAdapter() == s1bVar.L) {
            return false;
        }
        if (!s1bVar.r1 || yyaVar.y == 11) {
            int i4 = yyaVar.y;
            if (i4 == 7 && (view2 instanceof jfe)) {
                if (g0bVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= g0bVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) g0bVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= g0bVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = g0bVar.d.participants.participants.get(i2);
                oo9 oo9Var = (oo9) view2.getParent();
                while (true) {
                    if (i3 >= oo9Var.getChildCount()) {
                        break;
                    }
                    View childAt = oo9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return s1bVar.U0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof rxa)) {
                return s1bVar.T0(((rxa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof uxa)) {
                return s1bVar.T0(((uxa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof nxa)) {
                return s1bVar.T0(((nxa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof l13)) {
                return s1bVar.T0((vh7) ((l13) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (s1b.m0(i4) && s1bVar.p())) && (view2 instanceof v1b)) {
                vh7 messageObject = ((v1b) view2).getMessageObject();
                if (messageObject != null) {
                    return s1bVar.T0(messageObject, view2, yyaVar.y, true);
                }
                return false;
            }
            int i5 = yyaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                s1bVar.K.E(view2);
                return true;
            }
            f0b f0bVar = s1bVar.J;
            ArrayList arrayList = f0bVar.d;
            s1b s1bVar2 = f0bVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                rx1 rx1Var = new rx1(bundle);
                e eVar = s1bVar2.k1;
                krd krdVar = s1bVar2.u1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / e38.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, krdVar, s1bVar2.getContext());
                        qsd.h(ord.A8, krdVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(rx1Var);
                            return z;
                        }
                        c8 c8Var = new c8(s1bVar2.getContext(), false, false);
                        c8Var.k(qo6.M0(2131747376, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(e38.p2);
                        c8Var.setOnClickListener(new nta(f0bVar, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(s1bVar2.getContext(), false, false);
                        c8Var2.k(qo6.M0(2131746226, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(e38.p2);
                        c8Var2.setOnClickListener(new vf((Object) f0bVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(rx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, krdVar, s1bVar2.getContext());
                qsd.h(ord.A8, krdVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            bza bzaVar = yyaVar.h;
            co9 co9Var = bzaVar.X0;
            if (co9Var != null) {
                co9Var.e(i, view2);
                return true;
            }
            do9 do9Var = bzaVar.Y0;
            if (do9Var != null) {
                do9Var.d(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // fo9
    public final void g() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = an.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // fo9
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
