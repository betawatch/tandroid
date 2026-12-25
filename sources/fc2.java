// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fc2 extends hc2 {
    public xxb H0;

    @Override // hc2, do1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hc2, do1, ww5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // hc2, do1
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override // do1
    public ee2 getItemType() {
        return ee2.M;
    }

    @Override // hc2, do1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // hc2, do1, ww5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // hc2
    public final q8 i0(qh7 qh7Var, boolean z) {
        xxb xxbVar = this.H0;
        if (xxbVar == null) {
            xxbVar = new xxb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = xxbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) qh7Var.k.action;
        xxbVar.e = tL_messageActionSuggestBirthday.birthday;
        t3c t3cVar = new t3c(TextUtils.concat(qh7Var.v, ":"), 13.0f, null);
        t3cVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        t3cVar.a();
        t3cVar.o(xxbVar.getWidth() - cn.M(32.0f));
        xxbVar.f = t3cVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        t3c[] t3cVarArr = new t3c[i];
        xxbVar.g = t3cVarArr;
        xxbVar.h = new t3c[i];
        t3cVarArr[0] = new t3c(uo6.M0(2131751597, null), 11.0f, null);
        xxbVar.h[0] = new t3c(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, cn.o());
        xxbVar.g[1] = new t3c(uo6.M0(2131751596, null), 11.0f, null);
        t3c[] t3cVarArr2 = xxbVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        t3cVarArr2[1] = new t3c((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : uo6.M0(new int[]{2131748728, 2131750752, 2131748322, 2131754126, 2131748301, 2131748706, 2131748708, 2131753849, 2131745121, 2131747395, 2131747400, 2131751528}[i2], null), 11.0f, cn.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            xxbVar.g[2] = new t3c(uo6.M0(2131751592, null), 11.0f, null);
            xxbVar.h[2] = new t3c(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, cn.o());
        }
        xxbVar.i = !qh7Var.a4();
        z6c z6cVar = xxbVar.c;
        xxbVar.l.setColor(d7c.q1(0.12f, z6cVar != null ? z6cVar.a() : d7c.I.o() ? -1 : -16777216));
        xxbVar.j = new t3c(uo6.M0(2131743844, null), 14.0f, cn.o());
        return this.H0;
    }
}
