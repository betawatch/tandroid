// default package

import android.util.Log;

/* loaded from: classes.dex */
public final class ukd extends ljd {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ukd(ou9 ou9Var, String str, Object obj, byte b) {
        super(ou9Var, str, obj);
        this.i = b;
    }

    @Override // ljd
    public final /* synthetic */ Object d(String str) {
        switch (this.i) {
            case 0:
                if (tuf.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (tuf.d.matcher(str).matches()) {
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
