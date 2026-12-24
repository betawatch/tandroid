// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class db1 implements d46, Serializable {
    public static final Object NO_RECEIVER = cb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient d46 reflected;
    private final String signature;

    public db1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // d46
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // d46
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public d46 compute() {
        d46 d46Var = this.reflected;
        if (d46Var != null) {
            return d46Var;
        }
        d46 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public d46 computeReflected() {
        pj9.a.getClass();
        return this;
    }

    @Override // c46
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public e46 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return pj9.a(cls);
        }
        pj9.a.getClass();
        return new t48(cls);
    }

    @Override // d46
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract d46 getReflected();

    @Override // d46
    public i46 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // d46
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // d46
    public j46 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // d46
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // d46
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // d46
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
