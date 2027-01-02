// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lz6 implements xz6 {
    public final /* synthetic */ yz6 a;
    public final /* synthetic */ xt6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lz6(yz6 yz6Var, xt6 xt6Var, int i) {
        this.a = yz6Var;
        this.b = xt6Var;
        this.c = i;
    }

    @Override // xz6
    public final void a(ey6 ey6Var) {
        byte[] bArr;
        int i;
        xt6 xt6Var = this.b;
        if (TextUtils.isEmpty(xt6Var.a)) {
            dog.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = w36.a;
        String str = xt6Var.a;
        du6 du6Var = new du6();
        gu6 gu6Var = new gu6();
        List list = Collections.EMPTY_LIST;
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        iu6 iu6Var = new iu6();
        mu6 mu6Var = mu6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        lu6 lu6Var = new lu6((byte) 0, false);
        lu6Var.b = xt6Var.r;
        mu6 mu6Var2 = new mu6(lu6Var);
        CharSequence charSequence = xt6Var.b;
        vu6 vu6Var = new vu6();
        vu6Var.f = xt6Var.c;
        vu6Var.g = xt6Var.d;
        vu6Var.n = xt6Var.h;
        vu6Var.i = w36.c(null);
        Bitmap bitmap = xt6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (xt6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        xt6Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    dog.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = xt6Var.f;
        }
        if (bArr != null) {
            vu6Var.b(bArr, 3);
        }
        Bundle bundle = xt6Var.n;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        boolean z = true;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i = 1;
                } else if (j == 2) {
                    i = 2;
                } else if (j == 3) {
                    i = 3;
                } else if (j == 4) {
                    i = 4;
                } else if (j == 5) {
                    i = 5;
                } else if (j == 6) {
                    i = 6;
                }
                vu6Var.q = Integer.valueOf(i);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            vu6Var.q = Integer.valueOf(i);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        vu6Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            vu6Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            vu6Var.K = xp5.q(xp5.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            vu6Var.a = charSequence;
        } else {
            vu6Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            vu6Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            vu6Var.J = bundle2;
        }
        vu6Var.s = Boolean.TRUE;
        xu6 xu6Var = new xu6(vu6Var);
        if (gu6Var.b != null && gu6Var.a == null) {
            z = false;
        }
        d7i.q(z);
        pu6 pu6Var = new pu6(str2, new fu6(du6Var), null, new ju6(iu6Var), xu6Var, mu6Var2);
        yz6 yz6Var = this.a;
        f96 k = yz6Var.j.k(ey6Var, xp5.u(pu6Var));
        k.b(new qt4(k, new yq(yz6Var, this.c, ey6Var, false, (byte) 9), (byte) 0), new ce2(yz6Var, (byte) 3));
    }
}
