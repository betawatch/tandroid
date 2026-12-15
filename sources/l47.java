// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class l47 implements w47 {
    public final /* synthetic */ x47 a;
    public final /* synthetic */ vy6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ l47(x47 x47Var, vy6 vy6Var, int i) {
        this.a = x47Var;
        this.b = vy6Var;
        this.c = i;
    }

    @Override // w47
    public final void a(d37 d37Var) {
        byte[] bArr;
        vy6 vy6Var = this.b;
        if (TextUtils.isEmpty(vy6Var.a)) {
            nqd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = f96.a;
        String str = vy6Var.a;
        bz6 bz6Var = new bz6();
        ez6 ez6Var = new ez6();
        List list = Collections.EMPTY_LIST;
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        gz6 gz6Var = new gz6();
        jz6 jz6Var = jz6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = vy6Var.r;
        jz6 jz6Var2 = new jz6(lp3Var);
        CharSequence charSequence = vy6Var.b;
        tz6 tz6Var = new tz6();
        tz6Var.f = vy6Var.c;
        tz6Var.g = vy6Var.d;
        tz6Var.n = vy6Var.h;
        tz6Var.i = f96.c(null);
        Bitmap bitmap = vy6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (vy6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        vy6Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    nqd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = vy6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            tz6Var.b(bArr, 3);
        }
        Bundle bundle = vy6Var.n;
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
                tz6Var.q = Integer.valueOf(i2);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            tz6Var.q = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        tz6Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            tz6Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            tz6Var.K = bv5.q(bv5.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            tz6Var.a = charSequence;
        } else {
            tz6Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            tz6Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            tz6Var.J = bundle2;
        }
        tz6Var.s = Boolean.TRUE;
        vz6 vz6Var = new vz6(tz6Var);
        if (ez6Var.b != null && ez6Var.a == null) {
            z = false;
        }
        o7f.p(z);
        nz6 nz6Var = new nz6(str2, new dz6(bz6Var), null, new hz6(gz6Var), vz6Var, jz6Var2);
        x47 x47Var = this.a;
        qe6 k = x47Var.j.k(d37Var, bv5.u(nz6Var));
        k.b(new yw4(k, new kq(x47Var, d37Var, this.c), (byte) 0), new wg2(x47Var, (byte) 4));
    }
}
