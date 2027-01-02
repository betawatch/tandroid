// default package

import android.util.Log;

/* loaded from: classes.dex */
public final class blg extends sjg {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ blg(mlf mlfVar, String str, Object obj, byte b) {
        super(mlfVar, str, obj);
        this.i = b;
    }

    @Override // sjg
    public final /* synthetic */ Object d(String str) {
        switch (this.i) {
            case 0:
                if (oui.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (oui.d.matcher(str).matches()) {
                    return Boolean.FALSE;
                }
                String str2 = this.b;
                StringBuilder sb = new StringBuilder(str.length() + str2.length() + 28);
                sb.append("Invalid boolean value for ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str);
                Log.e("PhenotypeFlag", sb.toString());
                return null;
            default:
                return str;
        }
    }
}
