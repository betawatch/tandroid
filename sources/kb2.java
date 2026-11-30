// default package

import android.text.Spanned;
import java.util.Comparator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ kb2(Spanned spanned, byte b) {
        this.a = b;
        this.b = spanned;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int spanStart;
        int spanStart2;
        byte b = this.a;
        Spanned spanned = this.b;
        switch (b) {
            case 0:
                spanStart = spanned.getSpanStart((sk2) obj2);
                spanStart2 = spanned.getSpanStart((sk2) obj);
                break;
            case 1:
                spanStart = spanned.getSpanStart((vob) obj2);
                spanStart2 = spanned.getSpanStart((vob) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((om9) obj2);
                spanStart2 = spanned.getSpanStart((om9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
