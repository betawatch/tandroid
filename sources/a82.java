// default package

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a82 extends c82 {
    public ae H0;

    @Override // c82, pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // c82, pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // c82, pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public s92 getItemType() {
        return s92.M;
    }

    @Override // c82, pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // c82, pl1, am5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // c82
    public final q8 i0(n57 n57Var, boolean z) {
        ae aeVar = this.H0;
        if (aeVar == null) {
            aeVar = new ae(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = aeVar;
        }
        jcc jccVar = (jcc) n57Var.k.action;
        aeVar.f = jccVar.birthday;
        tre treVar = new tre(TextUtils.concat(n57Var.v, ":"), 13.0f, null);
        treVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        treVar.a();
        treVar.o(aeVar.getWidth() - pm.M(32.0f));
        aeVar.g = treVar;
        int i = (jccVar.birthday.flags & 1) != 0 ? 3 : 2;
        tre[] treVarArr = new tre[i];
        aeVar.h = treVarArr;
        aeVar.i = new tre[i];
        treVarArr[0] = new tre(md6.M0(2131751597, null), 11.0f, null);
        ((tre[]) aeVar.i)[0] = new tre(String.valueOf(jccVar.birthday.day), 11.0f, pm.o());
        ((tre[]) aeVar.h)[1] = new tre(md6.M0(2131751596, null), 11.0f, null);
        tre[] treVarArr2 = (tre[]) aeVar.i;
        int i2 = jccVar.birthday.month - 1;
        treVarArr2[1] = new tre((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : md6.M0(new int[]{2131748728, 2131750752, 2131748289, 2131754126, 2131748268, 2131748706, 2131748708, 2131753849, 2131745088, 2131747362, 2131747367, 2131751528}[i2], null), 11.0f, pm.o());
        if ((jccVar.birthday.flags & 1) != 0) {
            ((tre[]) aeVar.h)[2] = new tre(md6.M0(2131751592, null), 11.0f, null);
            ((tre[]) aeVar.i)[2] = new tre(String.valueOf(jccVar.birthday.year), 11.0f, pm.o());
        }
        aeVar.b = !n57Var.c4();
        ave aveVar = (ave) aeVar.d;
        ((Paint) aeVar.l).setColor(eve.q1(0.12f, aveVar != null ? aveVar.a() : eve.I.o() ? -1 : -16777216));
        aeVar.j = new tre(md6.M0(2131743746, null), 14.0f, pm.o());
        return this.H0;
    }
}
