// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gb2 extends ib2 {
    public bxb H0;

    @Override // ib2, hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ib2, hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ib2, hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override // hn1
    public ed2 getItemType() {
        return ed2.M;
    }

    @Override // ib2, hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ib2, hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ib2
    public final q8 j0(ug7 ug7Var, boolean z) {
        bxb bxbVar = this.H0;
        if (bxbVar == null) {
            bxbVar = new bxb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = bxbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) ug7Var.k.action;
        bxbVar.e = tL_messageActionSuggestBirthday.birthday;
        y2c y2cVar = new y2c(TextUtils.concat(ug7Var.v, ":"), 13.0f, null);
        y2cVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        y2cVar.a();
        y2cVar.o(bxbVar.getWidth() - cm.M(32.0f));
        bxbVar.f = y2cVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        y2c[] y2cVarArr = new y2c[i];
        bxbVar.g = y2cVarArr;
        bxbVar.h = new y2c[i];
        y2cVarArr[0] = new y2c(on6.M0(2131751633, null), 11.0f, null);
        bxbVar.h[0] = new y2c(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, cm.o());
        bxbVar.g[1] = new y2c(on6.M0(2131751632, null), 11.0f, null);
        y2c[] y2cVarArr2 = bxbVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        y2cVarArr2[1] = new y2c((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : on6.M0(new int[]{2131748771, 2131750788, 2131748365, 2131754158, 2131748344, 2131748749, 2131748751, 2131753881, 2131745163, 2131747436, 2131747441, 2131751564}[i2], null), 11.0f, cm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            bxbVar.g[2] = new y2c(on6.M0(2131751628, null), 11.0f, null);
            bxbVar.h[2] = new y2c(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, cm.o());
        }
        bxbVar.i = !ug7Var.T3();
        f6c f6cVar = bxbVar.c;
        bxbVar.l.setColor(j6c.p1(0.12f, f6cVar != null ? f6cVar.a() : j6c.I.o() ? -1 : -16777216));
        bxbVar.j = new y2c(on6.M0(2131743915, null), 14.0f, cm.o());
        return this.H0;
    }
}
