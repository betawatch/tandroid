// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ca2 extends ea2 {
    public irb E0;

    @Override // ea2, im1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ea2, im1, mr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ea2, im1
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override // im1
    public ac2 getItemType() {
        return ac2.J;
    }

    @Override // ea2, im1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ea2, im1, mr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ea2
    public final q8 j0(fc7 fc7Var, boolean z) {
        irb irbVar = this.E0;
        if (irbVar == null) {
            irbVar = new irb(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = irbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) fc7Var.k.action;
        irbVar.e = tL_messageActionSuggestBirthday.birthday;
        dxb dxbVar = new dxb(TextUtils.concat(fc7Var.v, ":"), 13.0f, null);
        dxbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dxbVar.a();
        dxbVar.o(irbVar.getWidth() - bm.M(32.0f));
        irbVar.f = dxbVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        dxb[] dxbVarArr = new dxb[i];
        irbVar.g = dxbVarArr;
        irbVar.h = new dxb[i];
        dxbVarArr[0] = new dxb(wi6.M0(2131751630, null), 11.0f, null);
        irbVar.h[0] = new dxb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        irbVar.g[1] = new dxb(wi6.M0(2131751629, null), 11.0f, null);
        dxb[] dxbVarArr2 = irbVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        dxbVarArr2[1] = new dxb((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : wi6.M0(new int[]{2131748758, 2131750785, 2131748352, 2131754158, 2131748331, 2131748736, 2131748738, 2131753881, 2131745149, 2131747423, 2131747428, 2131751561}[i2], null), 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            irbVar.g[2] = new dxb(wi6.M0(2131751625, null), 11.0f, null);
            irbVar.h[2] = new dxb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        irbVar.i = !fc7Var.Y3();
        k0c k0cVar = irbVar.c;
        irbVar.l.setColor(p0c.p1(0.12f, k0cVar != null ? k0cVar.a() : p0c.I.o() ? -1 : -16777216));
        irbVar.j = new dxb(wi6.M0(2131743872, null), 14.0f, bm.o());
        return this.E0;
    }
}
