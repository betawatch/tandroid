// default package

import android.util.Log;

/* loaded from: classes.dex */
public final class cif extends tgf {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cif(sg8 sg8Var, String str, Object obj, byte b) {
        super(sg8Var, str, obj);
        this.i = b;
    }

    @Override // tgf
    public final /* synthetic */ Object d(String str) {
        switch (this.i) {
            case 0:
                if (urh.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (urh.d.matcher(str).matches()) {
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
