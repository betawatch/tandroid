// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kdi {
    public static fec a(i0d i0dVar) {
        fec fecVar = i0dVar.media;
        if (fecVar instanceof yec) {
            yec yecVar = (yec) fecVar;
            fec fecVar2 = null;
            if (!yecVar.extended_media.isEmpty()) {
                zdc zdcVar = yecVar.extended_media.get(0);
                if (zdcVar instanceof aec) {
                    fecVar2 = ((aec) zdcVar).media;
                }
            }
            if (fecVar2 != null) {
                return fecVar2;
            }
        }
        return i0dVar.media;
    }
}
