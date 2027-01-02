// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class usi extends wsi {
    @Override // wsi
    public final void a(long j, Object obj) {
        jqi jqiVar = (jqi) ((bsi) eui.g(obj, j));
        if (jqiVar.a) {
            jqiVar.a = false;
        }
    }

    @Override // wsi
    public final void b(long j, Object obj, Object obj2) {
        bsi bsiVar = (bsi) eui.g(obj, j);
        bsi bsiVar2 = (bsi) eui.g(obj2, j);
        int size = bsiVar.size();
        int size2 = bsiVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((jqi) bsiVar).a) {
                bsiVar = bsiVar.zzg(size2 + size);
            }
            bsiVar.addAll(bsiVar2);
        }
        if (size > 0) {
            bsiVar2 = bsiVar;
        }
        eui.i(obj, j, bsiVar2);
    }
}
