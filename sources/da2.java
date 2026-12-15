// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class da2 extends fa2 {
    public zob E0;

    @Override // fa2, lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fa2, lm1, zq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fa2, lm1
    public ta7 getCurrentPosition() {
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

    @Override // fa2, lm1, zq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fa2
    public final q8 j0(bb7 bb7Var, boolean z) {
        zob zobVar = this.E0;
        if (zobVar == null) {
            zobVar = new zob(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = zobVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) bb7Var.k.action;
        zobVar.e = tL_messageActionSuggestBirthday.birthday;
        vub vubVar = new vub(TextUtils.concat(bb7Var.v, ":"), 13.0f, null);
        vubVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vubVar.a();
        vubVar.o(zobVar.getWidth() - bm.M(32.0f));
        zobVar.f = vubVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        vub[] vubVarArr = new vub[i];
        zobVar.g = vubVarArr;
        zobVar.h = new vub[i];
        vubVarArr[0] = new vub(ii6.M0(2131751633, null), 11.0f, null);
        zobVar.h[0] = new vub(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        zobVar.g[1] = new vub(ii6.M0(2131751632, null), 11.0f, null);
        vub[] vubVarArr2 = zobVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        vubVarArr2[1] = new vub((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : ii6.M0(new int[]{2131748807, 2131750788, 2131748401, 2131754158, 2131748380, 2131748785, 2131748787, 2131753881, 2131745199, 2131747472, 2131747477, 2131751564}[i2], null), 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            zobVar.g[2] = new vub(ii6.M0(2131751628, null), 11.0f, null);
            zobVar.h[2] = new vub(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        zobVar.i = !bb7Var.Q3();
        ayb aybVar = zobVar.c;
        zobVar.l.setColor(eyb.p1(0.12f, aybVar != null ? aybVar.a() : eyb.I.o() ? -1 : -16777216));
        zobVar.j = new vub(ii6.M0(2131743951, null), 14.0f, bm.o());
        return this.E0;
    }
}
