// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fo7 {
    public final long a;
    public final zvc b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public String i;
    public boolean j;
    public boolean k;

    public fo7(zvc zvcVar) {
        long j = epg.b;
        epg.b = 1 + j;
        this.a = j;
        this.b = zvcVar;
        String str = zvcVar.title;
        this.c = str == null ? "" : str;
        String str2 = zvcVar.message;
        this.d = str2 == null ? "" : str2;
        String str3 = zvcVar.button_text;
        this.e = str3 != null ? str3 : "";
        this.f = zvcVar.url;
        this.g = zvcVar.sponsor_info;
        this.h = zvcVar.additional_info;
    }
}
