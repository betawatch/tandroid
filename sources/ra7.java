// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ra7 implements db7 {
    public final /* synthetic */ eb7 a;
    public final /* synthetic */ f57 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ra7(eb7 eb7Var, f57 f57Var, int i) {
        this.a = eb7Var;
        this.b = f57Var;
        this.c = i;
    }

    @Override // db7
    public final void a(l97 l97Var) {
        byte[] bArr;
        int i;
        f57 f57Var = this.b;
        if (TextUtils.isEmpty(f57Var.a)) {
            flf.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = if6.a;
        String str = f57Var.a;
        l57 l57Var = new l57();
        o57 o57Var = new o57();
        List list = Collections.EMPTY_LIST;
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        q57 q57Var = new q57();
        t57 t57Var = t57.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        s63 s63Var = new s63((byte) 22, false);
        s63Var.b = f57Var.r;
        t57 t57Var2 = new t57(s63Var);
        CharSequence charSequence = f57Var.b;
        d67 d67Var = new d67();
        d67Var.f = f57Var.c;
        d67Var.g = f57Var.d;
        d67Var.n = f57Var.h;
        d67Var.i = if6.c(null);
        Bitmap bitmap = f57Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (f57Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        f57Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    flf.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = f57Var.f;
        }
        if (bArr != null) {
            d67Var.b(bArr, 3);
        }
        Bundle bundle = f57Var.n;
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
                d67Var.q = Integer.valueOf(i);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            d67Var.q = Integer.valueOf(i);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        d67Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            d67Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            d67Var.K = r06.q(r06.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            d67Var.a = charSequence;
        } else {
            d67Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            d67Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            d67Var.J = bundle2;
        }
        d67Var.s = Boolean.TRUE;
        f67 f67Var = new f67(d67Var);
        if (o57Var.b != null && o57Var.a == null) {
            z = false;
        }
        v2h.q(z);
        x57 x57Var = new x57(str2, new n57(l57Var), null, new r57(q57Var), f67Var, t57Var2);
        eb7 eb7Var = this.a;
        vk6 k = eb7Var.j.k(l97Var, r06.u(x57Var));
        k.b(new y15(k, new jr(eb7Var, l97Var, this.c), (byte) 0), new ti2(eb7Var, (byte) 3));
    }
}
