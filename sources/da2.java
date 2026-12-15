// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class da2 extends fa2 {
    public bpb E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, br5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public va7 getCurrentPosition() {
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

    @Override // fa2, lm1, br5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(db7 db7Var, boolean z) {
        bpb bpbVar = this.E0;
        if (bpbVar == null) {
            bpbVar = new bpb(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = bpbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) db7Var.k.action;
        bpbVar.e = tL_messageActionSuggestBirthday.birthday;
        xub xubVar = new xub(TextUtils.concat(db7Var.v, ":"), 13.0f, null);
        xubVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        xubVar.a();
        xubVar.o(bpbVar.getWidth() - bm.M(32.0f));
        bpbVar.f = xubVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        xub[] xubVarArr = new xub[i];
        bpbVar.g = xubVarArr;
        bpbVar.h = new xub[i];
        xubVarArr[0] = new xub(ki6.M0(2131751633, null), 11.0f, null);
        bpbVar.h[0] = new xub(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        bpbVar.g[1] = new xub(ki6.M0(2131751632, null), 11.0f, null);
        xub[] xubVarArr2 = bpbVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        xubVarArr2[1] = new xub((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : ki6.M0(new int[]{2131748807, 2131750788, 2131748401, 2131754158, 2131748380, 2131748785, 2131748787, 2131753881, 2131745199, 2131747472, 2131747477, 2131751564}[i2], null), 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            bpbVar.g[2] = new xub(ki6.M0(2131751628, null), 11.0f, null);
            bpbVar.h[2] = new xub(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        bpbVar.i = !db7Var.Q3();
        cyb cybVar = bpbVar.c;
        bpbVar.l.setColor(gyb.p1(0.12f, cybVar != null ? cybVar.a() : gyb.I.o() ? -1 : -16777216));
        bpbVar.j = new xub(ki6.M0(2131743951, null), 14.0f, bm.o());
        return this.E0;
    }
}
