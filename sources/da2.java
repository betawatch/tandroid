// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class da2 extends fa2 {
    public wob E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, yq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public sa7 getCurrentPosition() {
        return null;
    }

    @Override // lm1
    public bc2 getItemType() {
        return bc2.J;
    }

    @Override // fa2, lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // fa2, lm1, yq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(ab7 ab7Var, boolean z) {
        wob wobVar = this.E0;
        if (wobVar == null) {
            wobVar = new wob(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = wobVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) ab7Var.k.action;
        wobVar.e = tL_messageActionSuggestBirthday.birthday;
        tub tubVar = new tub(TextUtils.concat(ab7Var.v, ":"), 13.0f, null);
        tubVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        tubVar.a();
        tubVar.o(wobVar.getWidth() - bm.M(32.0f));
        wobVar.f = tubVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        tub[] tubVarArr = new tub[i];
        wobVar.g = tubVarArr;
        wobVar.h = new tub[i];
        tubVarArr[0] = new tub(hi6.M0(2131751633, null), 11.0f, null);
        wobVar.h[0] = new tub(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        wobVar.g[1] = new tub(hi6.M0(2131751632, null), 11.0f, null);
        tub[] tubVarArr2 = wobVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        tubVarArr2[1] = new tub((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : hi6.M0(new int[]{2131748807, 2131750788, 2131748401, 2131754158, 2131748380, 2131748785, 2131748787, 2131753881, 2131745199, 2131747472, 2131747477, 2131751564}[i2], null), 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            wobVar.g[2] = new tub(hi6.M0(2131751628, null), 11.0f, null);
            wobVar.h[2] = new tub(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        wobVar.i = !ab7Var.Q3();
        yxb yxbVar = wobVar.c;
        wobVar.l.setColor(cyb.p1(0.12f, yxbVar != null ? yxbVar.a() : cyb.I.o() ? -1 : -16777216));
        wobVar.j = new tub(hi6.M0(2131743951, null), 14.0f, bm.o());
        return this.E0;
    }
}
