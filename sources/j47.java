// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j47 implements u47 {
    public final /* synthetic */ v47 a;
    public final /* synthetic */ ty6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ j47(v47 v47Var, ty6 ty6Var, int i) {
        this.a = v47Var;
        this.b = ty6Var;
        this.c = i;
    }

    @Override // u47
    public final void a(b37 b37Var) {
        byte[] bArr;
        ty6 ty6Var = this.b;
        if (TextUtils.isEmpty(ty6Var.a)) {
            lqd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = d96.a;
        String str = ty6Var.a;
        zy6 zy6Var = new zy6();
        cz6 cz6Var = new cz6();
        List list = Collections.EMPTY_LIST;
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        ez6 ez6Var = new ez6();
        hz6 hz6Var = hz6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = ty6Var.r;
        hz6 hz6Var2 = new hz6(lp3Var);
        CharSequence charSequence = ty6Var.b;
        rz6 rz6Var = new rz6();
        rz6Var.f = ty6Var.c;
        rz6Var.g = ty6Var.d;
        rz6Var.n = ty6Var.h;
        rz6Var.i = d96.c(null);
        Bitmap bitmap = ty6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (ty6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        ty6Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    lqd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = ty6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            rz6Var.b(bArr, 3);
        }
        Bundle bundle = ty6Var.n;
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
                rz6Var.q = Integer.valueOf(i2);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            rz6Var.q = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        rz6Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            rz6Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            rz6Var.K = zu5.q(zu5.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            rz6Var.a = charSequence;
        } else {
            rz6Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            rz6Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            rz6Var.J = bundle2;
        }
        rz6Var.s = Boolean.TRUE;
        tz6 tz6Var = new tz6(rz6Var);
        if (cz6Var.b != null && cz6Var.a == null) {
            z = false;
        }
        m7f.p(z);
        lz6 lz6Var = new lz6(str2, new bz6(zy6Var), null, new fz6(ez6Var), tz6Var, hz6Var2);
        v47 v47Var = this.a;
        oe6 k = v47Var.j.k(b37Var, zu5.u(lz6Var));
        k.b(new ww4(k, new kq(v47Var, b37Var, this.c), (byte) 0), new wg2(v47Var, (byte) 4));
    }
}
