// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class r27 implements d37 {
    public final /* synthetic */ e37 a;
    public final /* synthetic */ bx6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r27(e37 e37Var, bx6 bx6Var, int i) {
        this.a = e37Var;
        this.b = bx6Var;
        this.c = i;
    }

    @Override // d37
    public final void a(l17 l17Var) {
        byte[] bArr;
        bx6 bx6Var = this.b;
        if (TextUtils.isEmpty(bx6Var.a)) {
            vnd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = z66.a;
        String str = bx6Var.a;
        hx6 hx6Var = new hx6();
        kx6 kx6Var = new kx6();
        List list = Collections.EMPTY_LIST;
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        mx6 mx6Var = new mx6();
        px6 px6Var = px6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        uo3 uo3Var = new uo3((byte) 17, false);
        uo3Var.b = bx6Var.r;
        px6 px6Var2 = new px6(uo3Var);
        CharSequence charSequence = bx6Var.b;
        zx6 zx6Var = new zx6();
        zx6Var.f = bx6Var.c;
        zx6Var.g = bx6Var.d;
        zx6Var.n = bx6Var.h;
        zx6Var.i = z66.c(null);
        Bitmap bitmap = bx6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (bx6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        bx6Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    vnd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = bx6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            zx6Var.b(bArr, 3);
        }
        Bundle bundle = bx6Var.n;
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
                zx6Var.q = Integer.valueOf(i2);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            zx6Var.q = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        zx6Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            zx6Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            zx6Var.K = ys5.q(ys5.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            zx6Var.a = charSequence;
        } else {
            zx6Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            zx6Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            zx6Var.J = bundle2;
        }
        zx6Var.s = Boolean.TRUE;
        by6 by6Var = new by6(zx6Var);
        if (kx6Var.b != null && kx6Var.a == null) {
            z = false;
        }
        u4f.p(z);
        tx6 tx6Var = new tx6(str2, new jx6(hx6Var), null, new nx6(mx6Var), by6Var, px6Var2);
        e37 e37Var = this.a;
        lc6 k = e37Var.j.k(l17Var, ys5.u(tx6Var));
        k.b(new dw4(k, new cq(e37Var, l17Var, this.c), (byte) 0), new kg2(e37Var, (byte) 4));
    }
}
