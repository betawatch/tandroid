// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hc2 extends jc2 {
    public dzb H0;

    @Override // jc2, fo1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // jc2, fo1, ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // jc2, fo1
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override // fo1
    public fe2 getItemType() {
        return fe2.M;
    }

    @Override // jc2, fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // jc2, fo1, ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // jc2
    public final q8 i0(fi7 fi7Var, boolean z) {
        dzb dzbVar = this.H0;
        if (dzbVar == null) {
            dzbVar = new dzb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = dzbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) fi7Var.k.action;
        dzbVar.e = tL_messageActionSuggestBirthday.birthday;
        z4c z4cVar = new z4c(TextUtils.concat(fi7Var.v, ":"), 13.0f, null);
        z4cVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        z4cVar.a();
        z4cVar.o(dzbVar.getWidth() - cn.M(32.0f));
        dzbVar.f = z4cVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        z4c[] z4cVarArr = new z4c[i];
        dzbVar.g = z4cVarArr;
        dzbVar.h = new z4c[i];
        z4cVarArr[0] = new z4c(xo6.M0(2131751597, null), 11.0f, null);
        dzbVar.h[0] = new z4c(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, cn.o());
        dzbVar.g[1] = new z4c(xo6.M0(2131751596, null), 11.0f, null);
        z4c[] z4cVarArr2 = dzbVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        z4cVarArr2[1] = new z4c((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : xo6.M0(new int[]{2131748725, 2131750752, 2131748319, 2131754126, 2131748298, 2131748703, 2131748705, 2131753849, 2131745118, 2131747392, 2131747397, 2131751528}[i2], null), 11.0f, cn.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            dzbVar.g[2] = new z4c(xo6.M0(2131751592, null), 11.0f, null);
            dzbVar.h[2] = new z4c(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, cn.o());
        }
        dzbVar.i = !fi7Var.a4();
        h8c h8cVar = dzbVar.c;
        dzbVar.l.setColor(l8c.q1(0.12f, h8cVar != null ? h8cVar.a() : l8c.I.o() ? -1 : -16777216));
        dzbVar.j = new z4c(xo6.M0(2131743841, null), 14.0f, cn.o());
        return this.H0;
    }
}
