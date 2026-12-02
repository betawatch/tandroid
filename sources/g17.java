// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class g17 implements s17 {
    public final /* synthetic */ t17 a;
    public final /* synthetic */ qv6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ g17(t17 t17Var, qv6 qv6Var, int i) {
        this.a = t17Var;
        this.b = qv6Var;
        this.c = i;
    }

    @Override // s17
    public final void a(a07 a07Var) {
        byte[] bArr;
        qv6 qv6Var = this.b;
        if (TextUtils.isEmpty(qv6Var.a)) {
            bld.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = p56.a;
        String str = qv6Var.a;
        wv6 wv6Var = new wv6();
        zv6 zv6Var = new zv6();
        List list = Collections.EMPTY_LIST;
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        bw6 bw6Var = new bw6();
        ew6 ew6Var = ew6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        un3 un3Var = new un3((byte) 17, false);
        un3Var.b = qv6Var.r;
        ew6 ew6Var2 = new ew6(un3Var);
        CharSequence charSequence = qv6Var.b;
        ow6 ow6Var = new ow6();
        ow6Var.f = qv6Var.c;
        ow6Var.g = qv6Var.d;
        ow6Var.n = qv6Var.h;
        ow6Var.i = p56.c(null);
        Bitmap bitmap = qv6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (qv6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        qv6Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    bld.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = qv6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            ow6Var.b(bArr, 3);
        }
        Bundle bundle = qv6Var.n;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        boolean z = true;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i2 = 1;
                } else if (j == 2) {
                    i2 = 2;
                } else if (j != 3) {
                    if (j == 4) {
                        i2 = 4;
                    } else if (j == 5) {
                        i2 = 5;
                    } else if (j == 6) {
                        i2 = 6;
                    }
                }
                ow6Var.q = Integer.valueOf(i2);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            ow6Var.q = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        ow6Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            ow6Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            ow6Var.K = or5.q(or5.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            ow6Var.a = charSequence;
        } else {
            ow6Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            ow6Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            ow6Var.J = bundle2;
        }
        ow6Var.s = Boolean.TRUE;
        qw6 qw6Var = new qw6(ow6Var);
        if (zv6Var.b != null && zv6Var.a == null) {
            z = false;
        }
        y1f.p(z);
        iw6 iw6Var = new iw6(str2, new yv6(wv6Var), null, new cw6(bw6Var), qw6Var, ew6Var2);
        t17 t17Var = this.a;
        bb6 k = t17Var.j.k(a07Var, or5.u(iw6Var));
        k.b(new vu4(k, new jp(t17Var, a07Var, this.c), (byte) 0), new sf2(t17Var, (byte) 4));
    }
}
