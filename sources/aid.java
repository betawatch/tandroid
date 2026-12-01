// default package

import android.util.Log;

/* loaded from: classes.dex */
public final class aid extends rgd {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aid(gs9 gs9Var, String str, Object obj, byte b) {
        super(gs9Var, str, obj);
        this.i = b;
    }

    @Override // rgd
    public final /* synthetic */ Object d(String str) {
        switch (this.i) {
            case 0:
                if (xrf.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (xrf.d.matcher(str).matches()) {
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
