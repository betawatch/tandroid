// default package

import android.net.Uri;
import android.util.Base64;
import android.util.SparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sm8 {
    public final SparseArray a = new SparseArray();

    public static int a(i3c i3cVar, v2c v2cVar) {
        if (i3cVar.attached_media == v2cVar) {
            return -2;
        }
        if (i3cVar.solution_media == v2cVar) {
            return -3;
        }
        int size = i3cVar.poll.answers.size();
        for (int i = 0; i < size; i++) {
            if (i3cVar.poll.answers.get(i).input_media == v2cVar) {
                return i;
            }
        }
        return -1;
    }

    public static String c(int i, fac facVar) {
        SparseArray<String> sparseArray;
        if (facVar == null || (sparseArray = facVar.pollMediaAttachPaths) == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    public static v2c d(i3c i3cVar) {
        v2c v2cVar = i3cVar.attached_media;
        if (v2cVar != null) {
            return v2cVar;
        }
        v2c v2cVar2 = i3cVar.solution_media;
        if (v2cVar2 != null) {
            return v2cVar2;
        }
        int size = i3cVar.poll.answers.size();
        for (int i = 0; i < size; i++) {
            v2c v2cVar3 = i3cVar.poll.answers.get(i).input_media;
            if (v2cVar3 != null) {
                return v2cVar3;
            }
        }
        return null;
    }

    public static v2c e(i3c i3cVar, int i) {
        toc tocVar;
        if (i == -2) {
            return i3cVar.attached_media;
        }
        if (i == -3) {
            return i3cVar.solution_media;
        }
        if (i < 0 || i >= i3cVar.poll.answers.size() || (tocVar = i3cVar.poll.answers.get(i)) == null) {
            return null;
        }
        return tocVar.input_media;
    }

    public static mfc f(hgc hgcVar, int i) {
        toc tocVar;
        if (i == -2) {
            return hgcVar.attached_media;
        }
        if (i == -3) {
            return hgcVar.results.solution_media;
        }
        if (i < 0 || i >= hgcVar.poll.answers.size() || (tocVar = hgcVar.poll.answers.get(i)) == null) {
            return null;
        }
        return tocVar.media;
    }

    public static byte[] g(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("option");
            if (queryParameter != null) {
                return Base64.decode(queryParameter, 9);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void i(i3c i3cVar, int i) {
        toc tocVar;
        if (i == -2) {
            i3cVar.attached_media = null;
            return;
        }
        if (i == -3) {
            i3cVar.solution_media = null;
        } else {
            if (i < 0 || i >= i3cVar.poll.answers.size() || (tocVar = i3cVar.poll.answers.get(i)) == null) {
                return;
            }
            tocVar.input_media = null;
        }
    }

    public static void j(fac facVar, String str, int i) {
        if (facVar == null) {
            return;
        }
        SparseArray<String> sparseArray = facVar.pollMediaAttachPaths;
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            facVar.pollMediaAttachPaths = sparseArray;
        }
        sparseArray.put(i, str);
    }

    public static void k(i3c i3cVar, int i, v2c v2cVar) {
        if (i == -2) {
            i3cVar.attached_media = v2cVar;
            return;
        }
        if (i == -3) {
            i3cVar.solution_media = v2cVar;
            return;
        }
        if (i < 0 || i >= i3cVar.poll.answers.size()) {
            return;
        }
        toc tocVar = i3cVar.poll.answers.get(i);
        if (tocVar instanceof woc) {
            tocVar.input_media = v2cVar;
            return;
        }
        woc wocVar = new woc();
        wocVar.input_media = v2cVar;
        wocVar.text = tocVar.text;
        wocVar.media = tocVar.media;
        wocVar.option = tocVar.option;
        i3cVar.poll.answers.set(i, wocVar);
    }

    public static void l(hgc hgcVar, int i, mfc mfcVar) {
        if (i == -2) {
            hgcVar.attached_media = mfcVar;
            return;
        }
        if (i == -3) {
            hgcVar.results.solution_media = mfcVar;
            return;
        }
        if (i < 0 || i >= hgcVar.poll.answers.size()) {
            return;
        }
        toc tocVar = hgcVar.poll.answers.get(i);
        if (tocVar instanceof woc) {
            xoc xocVar = new xoc();
            xocVar.text = tocVar.text;
            xocVar.option = new byte[]{(byte) (i + 48)};
            xocVar.media = mfcVar;
            hgcVar.poll.answers.set(i, xocVar);
            return;
        }
        tocVar.media = mfcVar;
        woc wocVar = new woc();
        wocVar.text = tocVar.text;
        wocVar.media = tocVar.media;
        wocVar.option = tocVar.option;
    }

    public final jm8 b(int i) {
        return (jm8) this.a.get(i);
    }

    public final void h(int i) {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (sparseArray.keyAt(i2) > i) {
                if (i >= 0) {
                    SparseArray clone = sparseArray.clone();
                    sparseArray.clear();
                    int size2 = clone.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        int keyAt = clone.keyAt(i3);
                        jm8 jm8Var = (jm8) clone.valueAt(i3);
                        if (keyAt < i) {
                            sparseArray.put(keyAt, jm8Var);
                        }
                        if (keyAt > i) {
                            sparseArray.put(keyAt - 1, jm8Var);
                        }
                    }
                    return;
                }
                return;
            }
        }
        sparseArray.remove(i);
    }
}
