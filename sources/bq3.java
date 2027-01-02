// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bq3 extends rsb {
    public final j1d a;
    public final dsb b;
    public final dve c;
    public final cve d;

    public bq3(j1d j1dVar) {
        this.a = j1dVar;
        dve Q0 = eve.Q0(eve.p0(j1dVar));
        this.c = Q0;
        Q0.getClass();
        cve cveVar = new cve();
        dve.g(cveVar, j1dVar);
        cveVar.b = Q0;
        this.d = cveVar;
        mbd mbdVar = j1dVar.wallpaper;
        if (!(mbdVar instanceof qbd)) {
            this.id = -2147483648L;
            this.dc_id = TLObject.FLAG_31;
            return;
        }
        dsb dsbVar = ((qbd) mbdVar).document;
        this.b = dsbVar;
        this.id = dsbVar.id;
        this.access_hash = dsbVar.access_hash;
        this.file_reference = dsbVar.file_reference;
        this.user_id = dsbVar.user_id;
        this.date = dsbVar.date;
        this.file_name = dsbVar.file_name;
        this.mime_type = dsbVar.mime_type;
        this.size = dsbVar.size;
        this.thumbs = dsbVar.thumbs;
        this.version = dsbVar.version;
        this.dc_id = dsbVar.dc_id;
        this.key = dsbVar.key;
        this.iv = dsbVar.iv;
        this.attributes = dsbVar.attributes;
    }
}
