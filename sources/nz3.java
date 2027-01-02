// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nz3 {
    public dve a;
    public i1d b;
    public lob c;
    public int d;
    public int e = -1;
    public SparseIntArray f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public final long a() {
        i1d i1dVar = this.b;
        if (i1dVar != null) {
            return i1dVar.id;
        }
        lob lobVar = this.c;
        if (lobVar != null) {
            return lobVar.gift.gift_id;
        }
        return 0L;
    }

    public final j1d b(int i) {
        ArrayList<j1d> arrayList;
        i1d i1dVar = this.b;
        if (i1dVar == null) {
            lob lobVar = this.c;
            if (lobVar != null) {
                arrayList = lobVar.theme_settings;
            }
            return null;
        }
        arrayList = i1dVar.settings;
        if (arrayList != null && i >= 0 && arrayList.size() > i) {
            return arrayList.get(i);
        }
        return null;
    }
}
