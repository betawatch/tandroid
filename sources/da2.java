// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class da2 extends fa2 {
    public pob E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, wq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public pa7 getCurrentPosition() {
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

    @Override // fa2, lm1, wq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(xa7 xa7Var, boolean z) {
        pob pobVar = this.E0;
        if (pobVar == null) {
            pobVar = new pob(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = pobVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) xa7Var.k.action;
        pobVar.e = tL_messageActionSuggestBirthday.birthday;
        mub mubVar = new mub(TextUtils.concat(xa7Var.v, ":"), 13.0f, null);
        mubVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mubVar.a();
        mubVar.o(pobVar.getWidth() - bm.M(32.0f));
        pobVar.f = mubVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        mub[] mubVarArr = new mub[i];
        pobVar.g = mubVarArr;
        pobVar.h = new mub[i];
        mubVarArr[0] = new mub(fi6.M0(2131751633, null), 11.0f, null);
        pobVar.h[0] = new mub(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        pobVar.g[1] = new mub(fi6.M0(2131751632, null), 11.0f, null);
        mub[] mubVarArr2 = pobVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        mubVarArr2[1] = new mub((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : fi6.M0(new int[]{2131748807, 2131750788, 2131748401, 2131754158, 2131748380, 2131748785, 2131748787, 2131753881, 2131745199, 2131747472, 2131747477, 2131751564}[i2], null), 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            pobVar.g[2] = new mub(fi6.M0(2131751628, null), 11.0f, null);
            pobVar.h[2] = new mub(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        pobVar.i = !xa7Var.Q3();
        rxb rxbVar = pobVar.c;
        pobVar.l.setColor(vxb.p1(0.12f, rxbVar != null ? rxbVar.a() : vxb.I.o() ? -1 : -16777216));
        pobVar.j = new mub(fi6.M0(2131743951, null), 14.0f, bm.o());
        return this.E0;
    }
}
